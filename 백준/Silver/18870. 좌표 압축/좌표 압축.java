import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] num = new int[N];
        int[] tmp = new int[N];
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0 ; i<N ; i++){
            num[i] = Integer.parseInt(st.nextToken());
            tmp[i] = num[i];
            map.put(num[i],-1);
        }
        Arrays.sort(tmp);
        int idx = 0;
        for(int i=0 ; i<N ; i++){
            if(map.get(tmp[i])==-1){
                map.put(tmp[i],idx);
                idx++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0 ; i<N ; i++){
            sb.append(map.get(num[i])).append(" ");
        }
        System.out.println(sb);
    }
}