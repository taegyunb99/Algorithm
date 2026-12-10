import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int[] arr = new int[N];
		
		st = new StringTokenizer(br.readLine());
		
		int budgetSum = 0;
		int maxNum = 0;
		for (int i=0; i<N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			budgetSum += arr[i];
			maxNum = Math.max(maxNum, arr[i]);
		}
		
		st = new StringTokenizer(br.readLine());
		int totalBudget = Integer.parseInt(st.nextToken());
		
		if (budgetSum <= totalBudget) {
			System.out.println(maxNum);
		} else {
			int low = 0;
			int high = maxNum;

			int answer = 0;
			while (low <= high) {
				int mid = (low + high) / 2;
				int sum = 0;
				
				for (int i=0; i<N; i++) {
					if (arr[i] >= mid) {
						sum += Math.min(arr[i], mid);
					} else {
						sum += arr[i];
					}
				}
				
				if (sum > totalBudget) {
					high = mid - 1;
				} else {
					answer = mid;
					low = mid + 1;
				}
			}
			
			System.out.println(answer);
		}
	}
}
