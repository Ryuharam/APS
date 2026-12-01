import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    static int[] port;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 게이트의 수 G (1 <= G <= 10^5)
        int G = Integer.parseInt(br.readLine());

        // 비행기의 수 P (1 <= P <= 10^5)
        int P = Integer.parseInt(br.readLine());

        port = new int[G+1];
        for(int i = 1; i <= G; i++) {
            port[i] = i;
        }

        int cnt = 0;

        for(int i=0 ; i<P ; i++){
            int p = Integer.parseInt(br.readLine());
            int gi = find(p);

            if(gi==0) break;

            union(gi, gi-1);
            cnt++;
        }

        System.out.println(cnt);
    }

    static int find(int p){
        if(port[p]==p) return p;
        return port[p] = find(port[p]);
    }

    static void union(int p, int q){
        int a = find(p);
        int b = find(q);

        port[a] = b;
    }
}