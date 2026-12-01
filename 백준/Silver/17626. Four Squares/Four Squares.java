import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] DP = new int[N+1];
        for(int i=1 ; i*i<=N ; i++){
            DP[i*i] = 1;
        }
        for(int i=1 ; i<=N ; i++){
            if(DP[i]!=0) continue;
            for(int j=1 ; j*j<=i ; j++){
                if(DP[i]==0){
                    DP[i] = DP[j*j] + DP[i-j*j];
                }else{
                    DP[i] = Math.min(DP[i],DP[j*j]+DP[i-j*j]);
                }
            }
        }
        System.out.println(DP[N]);
    }
}