import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int t=0 ; t<T ; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int cnt = 0;
            st = new StringTokenizer(br.readLine());
            for(int i=0 ; i<N ; i++){
                int tmp = Integer.parseInt(st.nextToken());
                cnt += tmp/K;
            }
            sb.append(cnt+"\n");
        }
        System.out.println(sb);
    }
}