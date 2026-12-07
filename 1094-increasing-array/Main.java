import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        String l = br.readLine();
        String[] arr = br.readLine().split(" ");
        long countMov = 0;
        // 3 2 5 1 7
        for (int i = 0; i < arr.length - 1; i++) {
            int prev = Integer.parseInt(arr[i]);
            int nextVal = Integer.parseInt(arr[i + 1]);
            if (nextVal < prev) {
                countMov += (prev - nextVal);
                arr[i + 1] = Integer.toString(prev);
            }
        }
        out.print(countMov);
        out.flush();
    }
}
