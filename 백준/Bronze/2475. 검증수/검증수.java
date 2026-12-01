import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws Exception {
		
		Scanner sc = new Scanner(System.in);
		
		int sum = 0;
		
		for(int i=0 ; i<5 ; i++) {
			int tmp = sc.nextInt();
			sum += tmp*tmp;
		}
		
		System.out.println(sum%10);
		
		
	}

}