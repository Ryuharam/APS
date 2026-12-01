import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String jae = br.readLine();
        String doc = br.readLine();

        System.out.println(doc.length() <= jae.length() ? "go" : "no");

    }
}