import java.io.*;

class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int tc = Integer.parseInt(br.readLine());
        int[] ans = new int[1001];

        long tmp = 1;

        for(int i=1 ; i<1001 ; i++){
            tmp *= i;

            while(tmp % 10 == 0){
                tmp /= 10;
            }

            tmp %= 1000000;

            ans[i] = (int)(tmp % 10);
        }

        for(int t=0 ; t<tc ; t++){
            int n = Integer.parseInt(br.readLine());
            sb.append(ans[n]).append("\n");
        }

        System.out.println(sb);

    }
}
