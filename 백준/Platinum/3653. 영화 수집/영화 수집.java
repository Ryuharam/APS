import java.io.*;
import java.util.*;

public class Main {
    
    static int N, M, top;
    static int[] tree;
    static int[] idx;
    
	public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int tc = Integer.parseInt(br.readLine());
        
        for(int t=0 ; t<tc ; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            int size = N+M;
            top = M - 1 + size;
            tree = new int[size*2];
            idx = new int[N+1];
            
            init();
            
            st = new StringTokenizer(br.readLine());
            
            for(int i=0 ; i<M ; i++){
                System.out.print(getAns(Integer.parseInt(st.nextToken()))+" ");            
            }
            System.out.println();
        }
	}
    
    static void init(){
        for(int i=N+M*2 ; i<N*2+M*2 ; i++){
            tree[i] = 1;
        }

        for(int i=1 ; i<=N ; i++){
            idx[i] = N + M*2 + i - 1;
        }
        
        for(int i=N+M-1 ; i>=0 ; i--){
            tree[i] = tree[i<<1] + tree[i<<1|1];
        }
    }
    
    static void update(int start, int diff){
        while(start>1){
            start >>= 1;
            tree[start] += diff;
        }
    }
    
    static int getAns(int book){
        int left = N+M;
        int right = idx[book] - 1;
        int answer = 0;
        
        while(left<=right){
            if(left%2==1){
                answer += tree[left];
                left++;
            }
            if(right%2==0){
                answer += tree[right];
                right--;
            }
            left >>= 1;
            right >>= 1;
        }
        
        tree[idx[book]] = 0;
        tree[top] = 1;
        
        update(idx[book], -1);
        update(top, 1);
        
        idx[book] = top;
        top--;
        
        return answer;
    }
}