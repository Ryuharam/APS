import java.util.Scanner;

public class Main {


	public static void main(String[] args) throws Exception {
		
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		
		int max = -1000000;
		int min = 1000000;
		
		for(int i=0 ; i<N ; i++) {
			int num = sc.nextInt();
			if(max<num) max = num;
			if(min>num) min = num;
		}
		
		System.out.println(min+" "+max);
		
		
	} // main


}
