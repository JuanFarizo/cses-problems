import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        String line = br.readLine();
        if (line != null) {
            long num = Integer.parseInt(line.trim());
            while (num != 1) {
                System.out.println(num);
                if ((num % 2) == 0) {
                    num /= 2;
                } else {
                    num = num * 3 + 1;
                }
            }
            System.out.println(num);
        }

        out.flush();
    }
}
