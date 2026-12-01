import java.util.Scanner;

public class Main {
	
	static int N;
	static int M;
	static int[] nums;
	static int max;
	
	public static void main(String[] args) throws Exception {
		
		Scanner sc = new Scanner(System.in);
		
		// 카드의 개수
		N = sc.nextInt();
		
		// 기준 수
		M = sc.nextInt();
		
		// 카드의 숫자들
		nums = new int[N];
		
		for(int i=0 ; i<N ; i++) {
			nums[i] = sc.nextInt();
		}
		
		max = 0;
		
		btk(0, 0, 0);
		
		System.out.println(max);
		
	}

	private static void btk(int sum, int depth, int idx) {
		
		if(depth==3) {
			if(sum<=M) {
				max = Math.max(sum, max);
			}
			return;
		}
		
		for(int i=idx ; i<N ; i++) {
			btk(sum+nums[i], depth+1, i+1);
		}
		
	}

}
