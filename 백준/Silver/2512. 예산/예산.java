import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		st = new StringTokenizer(br.readLine());
		
		int[] arr = new int[N];
		
		int total = 0;
		for (int i=0; i<N; i++) {
			int budget = Integer.parseInt(st.nextToken());
			total += budget;
			arr[i] = budget;
		}
		
		Arrays.sort(arr);
		
		st = new StringTokenizer(br.readLine());
		int totalBudget = Integer.parseInt(st.nextToken());
		
		if (total <= totalBudget) {
			System.out.println(arr[N-1]);
		} else {
			
			int share = totalBudget / N;
			
			for (int i=0; i<N; i++) {
				if (arr[i] <= share) {
					totalBudget -= arr[i];
				} else {
					share = totalBudget / (N-i);
					
					if (share < arr[i]) {
						break;
					} else {
						totalBudget -= arr[i];
					}
				}
			}
			
			System.out.println(share);
		}
	}
}
