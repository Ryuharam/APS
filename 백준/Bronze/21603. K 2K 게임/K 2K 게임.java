import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int k = K % 10;
        
        int cnt = 0;
        StringBuilder sb = new StringBuilder();
        for(int i=1 ; i<=N ; i++){
            if(k == i%10 || (2*k)%10 == i%10) continue;
            sb.append(i+" ");
            cnt++;
        }
        
        System.out.println(cnt);
        System.out.println(sb);
        
    }
}