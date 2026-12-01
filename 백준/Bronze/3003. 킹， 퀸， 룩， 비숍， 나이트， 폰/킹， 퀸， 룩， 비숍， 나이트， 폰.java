import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] need = {1,1,2,2,2,8};

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < 6; i++){
            int a = need[i] - Integer.parseInt(st.nextToken());
            sb.append(a).append(" ");
        }

        System.out.println(sb);

    }
}
