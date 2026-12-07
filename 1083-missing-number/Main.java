import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int num = Integer.parseInt(br.readLine());
        String[] split = br.readLine().split(" ");
        int[] arr = new int[num];
        for (int i = 0; i < split.length; i++) {
            int s = Integer.valueOf(split[i]);
            arr[s-1] = s;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                out.print(i+1);
                break;
            }
        }

        out.flush();
    }

}
