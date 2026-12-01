import java.io.*;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int b = 1;
        while((b * m + 1) % a != 0){
            b++;
        }

        int ans = (b*m+1)/a;

        System.out.println(ans);
    }
}
