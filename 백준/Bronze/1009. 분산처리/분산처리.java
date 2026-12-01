import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());

        for(int t=0 ; t<T ; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            a %= 10;

            switch(a){
                case 1:
                    sb.append(1);
                    break;
                case 2:
                    int tmp1 = b % 4;
                    if(tmp1 == 0){
                        sb.append(6);
                    }else if(tmp1 == 1){
                        sb.append(2);
                    }else if(tmp1 == 2){
                        sb.append(4);
                    }else if(tmp1 == 3){
                        sb.append(8);
                    }
                    break;
                case 3:
                    int tmp2 = b % 4;
                    if(tmp2 == 0){
                        sb.append(1);
                    }else if(tmp2 == 1){
                        sb.append(3);
                    }else if(tmp2 == 2){
                        sb.append(9);
                    }else if(tmp2 == 3){
                        sb.append(7);
                    }
                    break;
                case 4:
                    int tmp3 = b % 2;
                    if(tmp3 == 0){
                        sb.append(6);
                    }else if(tmp3 == 1){
                        sb.append(4);
                    }
                    break;
                case 5:
                    sb.append(5);
                    break;
                case 6:
                    sb.append(6);
                    break;
                case 7:
                    int tmp4 = b % 4;
                    if(tmp4 == 0){
                        sb.append(1);
                    }else if(tmp4 == 1){
                        sb.append(7);
                    }else if(tmp4 == 2){
                        sb.append(9);
                    }else if(tmp4 == 3){
                        sb.append(3);
                    }
                    break;
                case 8:
                    int tmp5 = b % 4;
                    if(tmp5 == 0){
                        sb.append(6);
                    }else if(tmp5 == 1){
                        sb.append(8);
                    }else if(tmp5 == 2){
                        sb.append(4);
                    }else if(tmp5 == 3){
                        sb.append(2);
                    }
                    break;
                case 9:
                    int tmp6 = b % 2;
                    if(tmp6 == 0){
                        sb.append(1);
                    }else if(tmp6 == 1){
                        sb.append(9);
                    }
                    break;
                case 0:
                    sb.append(10);
            }
            sb.append("\n");
        }

        System.out.println(sb);

    }

}
