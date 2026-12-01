import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		// 노드의 개수
		int N = Integer.parseInt(br.readLine());
		
		// 인접
		Map<Integer,List<Integer>> map = new HashMap<>();
		
		for(int i=0 ; i<N-1 ; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			if(!map.containsKey(a)) {
				map.put(a, new ArrayList<>());
				map.get(a).add(b);
			}else {
				map.get(a).add(b);
			}
			if(!map.containsKey(b)) {
				map.put(b, new ArrayList<>());
				map.get(b).add(a);
			}else {
				map.get(b).add(a);
			}
		}
		
		int[] parent = new int[N+1];
		Queue<Integer> queue = new LinkedList<>();
		boolean[] visited = new boolean[N+1];
		
		queue.add(1);
		visited[1] = true;
		
		while(!queue.isEmpty()) {
			int curr = queue.poll();
			
			for(int child : map.get(curr)) {
				if(!visited[child]) {
					parent[child] = curr;
					visited[child] = true;
					queue.add(child);
				}
			}
		}
		
		StringBuilder sb = new StringBuilder();
		for(int i=2 ; i<=N ; i++) {
			sb.append(parent[i]+"\n");
		}
		System.out.println(sb);
		
	}
}
