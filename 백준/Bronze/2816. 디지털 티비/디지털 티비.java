import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        String[] channels = new String[N];

        int idx1 = 0, idx2 = 0;
        for (int i = 0; i < N; i++) {
            channels[i] = br.readLine();
            if (channels[i].equals("KBS1")) idx1 = i;
            if (channels[i].equals("KBS2")) idx2 = i;
        }

        StringBuilder sb = new StringBuilder();


        for (int i = 0; i < idx1; i++) sb.append("1"); 
        for (int i = 0; i < idx1; i++) sb.append("4"); 


        if (idx2 < idx1) idx2++;

        // 2. KBS2를 1번으로 보내기
        for (int i = 0; i < idx2; i++) sb.append("1"); 
        for (int i = 1; i < idx2; i++) sb.append("4"); 

        System.out.println(sb);
    }
}
