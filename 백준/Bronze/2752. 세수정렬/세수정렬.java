import java.io.*;
import java.util.StringTokenizer;
import java.util.Arrays; 

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[3];
        arr[0] = Integer.parseInt(st.nextToken());
        arr[1] = Integer.parseInt(st.nextToken());
        arr[2] = Integer.parseInt(st.nextToken());
        
        Arrays.sort(arr);

        StringBuilder sb = new StringBuilder();

        for(int a : arr){
      
            sb.append(a).append(" ");
        }

        System.out.println(sb.toString().trim());
    }
}