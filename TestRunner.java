import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Generic CSES test runner.
 *
 * Usage (from the cses-problems root):
 *   java TestRunner.java <problem-folder> [timeoutSeconds]
 * e.g.
 *   java TestRunner.java 1068-weierd-algorithm
 *
 * Expects:  <problem-folder>/Main.java   and   <problem-folder>/test/N.in + N.out
 * Compares output token-by-token (whitespace-insensitive), like the CSES judge.
 */
public class TestRunner {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java TestRunner.java <problem-folder> [timeoutSeconds]");
            return;
        }
        Path problem = Paths.get(args[0]);
        long timeout = args.length > 1 ? Long.parseLong(args[1]) : 1;
        Path testDir = problem.resolve("test");
        Path mainSrc = problem.resolve("Main.java");

        if (!Files.exists(mainSrc)) { System.out.println("Missing " + mainSrc); return; }
        if (!Files.isDirectory(testDir)) { System.out.println("Missing " + testDir); return; }

        // Compile Main.java into a temp dir (uses the running JDK, no PATH needed)
        Path out = Files.createTempDirectory("cses-build");
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        if (javac == null) { System.out.println("No JDK compiler available (run with a JDK, not a JRE)"); return; }
        if (javac.run(null, null, null, "-d", out.toString(), mainSrc.toString()) != 0) {
            System.out.println("Compilation failed");
            return;
        }
        String javaBin = Paths.get(System.getProperty("java.home"), "bin", "java").toString();

        // Collect test numbers from *.in files, sorted numerically
        List<String> names = new ArrayList<>();
        try (var s = Files.list(testDir)) {
            s.map(p -> p.getFileName().toString()).filter(n -> n.endsWith(".in"))
             .map(n -> n.substring(0, n.length() - 3)).forEach(names::add);
        }
        names.sort(Comparator.comparing((String n) -> n.length()).thenComparing(n -> n));
        if (names.isEmpty()) { System.out.println("No .in files found in " + testDir); return; }

        int passed = 0;
        boolean shownFailure = false;
        for (String name : names) {
            Path in = testDir.resolve(name + ".in");
            Path exp = testDir.resolve(name + ".out");
            if (!Files.exists(exp)) { System.out.println("Test " + name + ": SKIP (no .out)"); continue; }

            Process p = new ProcessBuilder(javaBin, "-cp", out.toString(), "Main")
                    .redirectInput(in.toFile())
                    .redirectError(ProcessBuilder.Redirect.INHERIT)
                    .start();
            long t0 = System.nanoTime();
            // read stdout on a thread so a full pipe can't block the program
            var reader = new java.util.concurrent.CompletableFuture<String>();
            new Thread(() -> {
                try { reader.complete(new String(p.getInputStream().readAllBytes())); }
                catch (Exception e) { reader.completeExceptionally(e); }
            }).start();
            boolean done = p.waitFor(timeout + 5, TimeUnit.SECONDS); // +5s JVM startup slack
            if (!done) p.destroyForcibly();
            long ms = (System.nanoTime() - t0) / 1_000_000;
            String actual = done ? reader.get() : "";
            String expected = Files.readString(exp);

            if (!done) {
                System.out.println("Test " + name + ": TIMEOUT (> " + timeout + "s)");
            } else if (norm(actual).equals(norm(expected))) {
                System.out.println("Test " + name + ": PASS (" + ms + " ms)");
                passed++;
                continue;
            } else {
                System.out.println("Test " + name + ": FAIL (" + ms + " ms)");
                if (!shownFailure) {
                    shownFailure = true;
                    System.out.println("  Input:    " + clip(Files.readString(in)));
                    System.out.println("  Expected: " + clip(expected));
                    System.out.println("  Got:      " + clip(actual));
                }
            }
        }
        System.out.println("\n" + passed + "/" + names.size() + " passed");
    }

    static String norm(String s) { return s.trim().replaceAll("\\s+", " "); }

    static String clip(String s) {
        s = norm(s);
        return s.length() > 200 ? s.substring(0, 200) + "..." : s;
    }
}
