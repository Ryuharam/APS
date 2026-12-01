import java.io.*;

public class Main{

    static boolean[][] star;
    
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        star = new boolean[N][2*N-1];
        
        recursion(0, N-1, N);
        
        StringBuilder sb = new StringBuilder();
        
        for(int i=0 ; i<N ; i++){
            for(int j=0 ; j<2*N-1 ; j++){
                sb.append(star[i][j]?'*':' ');
            }
            sb.append("\n");
        }
        
        System.out.println(sb);
    }
    
    static void recursion(int r, int c, int n){
        if(n==3){
            star[r][c] = true;
            star[r+1][c-1] = star[r+1][c+1] = true;
            star[r+2][c-2] = star[r+2][c-1] = star[r+2][c] = star[r+2][c+1] = star[r+2][c+2] = true;
            return;
        }
        
        recursion(r, c, n/2);
        recursion(r+n/2,c-n/2,n/2);
        recursion(r+n/2,c+n/2,n/2);
    }
}