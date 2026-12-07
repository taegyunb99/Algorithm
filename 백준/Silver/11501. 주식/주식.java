import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int T = Integer.parseInt(st.nextToken());
		for (int tc=0; tc<T; tc++) {
			st = new StringTokenizer(br.readLine());
			int N = Integer.parseInt(st.nextToken());
			
			int[] arr = new int[N];
			st = new StringTokenizer(br.readLine());
			
			for (int i=0; i<N; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
		
			int max = Integer.MIN_VALUE;
			long sum = 0;
			for (int i=N-1; i>=0; i--) {
				if (arr[i] > max) {
					max = arr[i];
				} else {
					sum += max - arr[i];
				}
			}
			
			System.out.println(sum);
		}
	}
}
