import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        String noSol = "NO SOLUTION";
        int l = Integer.parseInt(br.readLine());
        if (l != 1 && l < 4) {
            out.print(noSol);
        } else {
            StringBuffer start = new StringBuffer();
            StringBuffer finish = new StringBuffer();
            for (int i = 1; i <= l; i++) {
                if (i % 2 == 0) {
                    start.append(i + " ");
                } else {
                    finish.append(i + " ");
                }
            }
            out.print(start.append(finish.toString().trim()));
        }
        out.flush();
    }

}
