import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int S = Integer.parseInt(st.nextToken());

		int[] arr = new int[N];
		
		st = new StringTokenizer(br.readLine());
		for (int i=0; i<N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		int left = 0;
		int right = 0;
		int cnt = Integer.MAX_VALUE;

		int curSum = arr[0];		
		while (left <= right && right < N) {
			if (curSum >= S) {
				int newCnt = right - left + 1;
				cnt = Math.min(cnt, newCnt);
                curSum -= arr[left];
				left++;
				
			} else if (curSum < S) {
				right++;
				
				if (right >= N) {
					break;
				}
				
				curSum += arr[right];
			}
		}
		
		if (cnt == Integer.MAX_VALUE) {
			System.out.println(0);
		} else {
			System.out.println(cnt);
		}
	}
}
