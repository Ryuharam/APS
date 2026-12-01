import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        if(N>=1000000){
            System.out.println((int)(N*0.2)+" "+(int)(N*0.8));
        }else if(N<1000000 && N>=500000){
            System.out.println((int)(N*0.15)+" "+(int)(N*0.85));
        }else if(N<500000 && N>=100000){
            System.out.println((int)(N*0.1)+" "+(int)(N*0.90));
        }else{
            System.out.println((int)(N*0.05)+" "+(int)(N*0.95));
        }

    }

}
