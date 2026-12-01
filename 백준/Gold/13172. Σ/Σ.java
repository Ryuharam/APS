import java.io.*;
import java.util.StringTokenizer;

public class Main {

    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int M = Integer.parseInt(br.readLine());
        long ans = 0;

        for(int i=0 ; i<M ; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());

            int[] fraction = getReducedFraction(n, s);

            if(fraction[0] == 1){
                ans += fraction[1]%MOD;
                ans %= MOD;
            }else{
                ans += (fraction[1]*getReverseModuler(fraction[0]))%MOD;
                ans %= MOD;
            }
        }
        System.out.println(ans);
    }

    private static long getReverseModuler(int i) {
        return pow(i, MOD-2);
    }

    private static long pow(int num, int cnt) {
        if(cnt <= 1 ) return num;
        long tmp = pow(num, cnt/2) % MOD;
        long tmp2 = (tmp * tmp) % MOD;
        return (cnt%2==0?tmp2:tmp2*num)%MOD;
    }

    private static int[] getReducedFraction(int n, int s) {
        int GCD = getGCD(n, s);
        return new int[]{n/GCD, s/GCD};
    }

    private static int getGCD(int n, int s) {
        if(n == 0 || s == 0) return n^s;

        return getGCD(s, n%s);
    }

}