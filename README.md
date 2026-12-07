# CSES Problems (Java)

Java solutions to problems from the [CSES Problem Set](https://cses.fi/problemset/), each with the official test data and a shared test runner.

## Structure

```
cses-problems/
├── TestRunner.java            # generic runner, shared by all problems
├── 1068-weierd-algorithm/
│   ├── Main.java              # solution
│   └── test/                  # N.in (input) + N.out (expected output)
└── 1083-missing-number/
    ├── Main.java
    └── test/
```

Each problem folder is named `<cses-id>-<slug>` and contains:

- `Main.java`: the solution. It reads from standard input and writes to standard output, as the CSES judge expects.
- `test/N.in` and `test/N.out`: input and expected output for test case `N`.

## Running the tests

From this folder (`cses-problems/`):

```
java TestRunner.java <problem-folder> [timeoutSeconds]
```

Examples:

```
java TestRunner.java 1068-weierd-algorithm
java TestRunner.java 1083-missing-number 2
```

The timeout defaults to 1 second per test. JVM startup gets 5 extra seconds of slack, so a timeout reflects a slow solution and not a slow JVM.

The runner needs a JDK (not just a JRE), because it compiles `Main.java` itself.

### What it does

1. Compiles `<problem-folder>/Main.java` into a temporary directory.
2. Finds every `test/N.in` file and sorts them numerically.
3. Runs `Main` as a separate process for each one, feeding it the `.in` file on standard input.
4. Compares the output to `N.out`, ignoring differences in whitespace (like the CSES judge).
5. Prints `PASS`, `FAIL` or `TIMEOUT` for each test with its time. On the first failure it also shows the input, the expected output and the actual output.
6. Prints a total, for example `14/14 passed`.

## Adding a new problem

1. Create a folder `<cses-id>-<slug>/`.
2. Add `Main.java` with the solution.
3. Create `test/` and put the CSES test files in it as `1.in`, `1.out`, `2.in`, `2.out`, and so on.
4. Run `java TestRunner.java <cses-id>-<slug>`.
