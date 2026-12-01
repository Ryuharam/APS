import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String guho = br.readLine();
        String ungwon = "";
        
        if("SONGDO".equals(guho)) ungwon = "HIGHSCHOOL";
        else if("CODE".equals(guho)) ungwon = "MASTER";
        else if("2023".equals(guho)) ungwon = "0611";
        else if("ALGORITHM".equals(guho)) ungwon = "CONTEST";
        
        System.out.println(ungwon);
    }

}