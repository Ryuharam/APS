import java.io.*;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());
        int H = Integer.parseInt(st.nextToken());

        StringBuilder sb = new StringBuilder();
        
        int max = W*W + H*H;

        for(int i=0 ; i<N ; i++){
            int num = Integer.parseInt(br.readLine());
            if(num*num <= max) sb.append("DA");
            else sb.append("NE");

            sb.append("\n");
        }

        System.out.println(sb);
    }
}