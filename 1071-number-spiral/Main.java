import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        int nTest = Integer.parseInt(br.readLine());
        for (int i = 0; i < nTest; i++) {
            String[] split = br.readLine().split(" ");
            long row = Integer.parseInt(split[0]);
            long col = Integer.parseInt(split[1]);
            long sol = 0;
            if (row == col) {
                long maxVal = row * row;
                sol = maxVal - (row - 1);
            } else if (row > col) {
                if (row % 2 == 0) {
                    sol = (row * row) - (col - 1);
                } else {
                    row = row - 1;
                    sol = (row * row) + col;
                }
            } else {
                if (col % 2 != 0) {
                    sol = (col * col) - (row - 1);
                } else {
                    col = col - 1;
                    sol = (col * col) + row;
                }
            }
            out.println(sol);
        }
        out.flush();
    }

}
