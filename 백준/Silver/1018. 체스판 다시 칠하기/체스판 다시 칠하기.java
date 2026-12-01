import java.io.*;
import java.util.*;

public class Main {
    
    static char[][] board;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        board = new char[N][M];
        
        for(int i=0 ; i<N ; i++){
            String line = br.readLine();
            for(int j=0 ; j<M ; j++){
                board[i][j] = line.charAt(j);
            }
        }
        
        int ans = 64;
        for(int i=0 ; i<=N-8 ; i++){
            for(int j=0 ; j<=M-8 ; j++){
                ans = Math.min(ans, cal(i,j));
            }
        }
        
        System.out.println(ans);
    }
    
    static int cal(int r, int c){
        int cnt1 = 0;
        int cnt2 = 0;
        
        char tmp = 'W';
        
        for(int i=0 ; i<8 ; i++){
            for(int j=0 ; j<8 ; j++){
                
                //System.out.println("board[r][c] = "+board[r+i][c+j]);
                //System.out.println("tmp = "+tmp);
                
                if(board[r+i][c+j]==tmp ){
                    cnt2++;
                }else{
                    cnt1++;
                }
                
                //System.out.println("cnt1 = "+cnt1+", cnt2 = "+cnt2);
                
                tmp = tmp=='W'? 'B':'W';
            }
            tmp = tmp=='W'?'B':'W';
        }
        return Math.min(cnt1, cnt2);
    }
}