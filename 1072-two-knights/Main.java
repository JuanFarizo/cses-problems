import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        // C(N, 2) = N · (N−1) / 2
        // ej.: 9 . (9 - 1) / 2 = 36
        // ej. 16 . (16 - 1) / 2 = 120
        int num = Integer.parseInt(br.readLine());
        for (int i = 1; i <= num; i++) {
            if (i == 1)
                out.println(0);
            if (i == 2)
                out.println(6);
            long boardSize = i * i;
            long comb = boardSize * (boardSize - 1) / 2;
            if (boardSize >= 9) {
                long play = (i - 1) * (i - 2) * 2 * 2;
                out.println(comb - play);
            }

        }

        out.flush();
    }

}

