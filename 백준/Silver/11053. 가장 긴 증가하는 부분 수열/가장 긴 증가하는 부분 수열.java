import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		st = new StringTokenizer(br.readLine());
		
		int[] dp = new int[N];
		int[] arr = new int[N];
		
		for (int i=0; i<N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			dp[i] = 1;  // 자신을 무조건 포함하니깐 초기값을 1로 지정
		}
		
		int answer = 0;  // 가장 긴 증가하는 부분 수열의 길이
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<i; j++) {
				if (arr[i] > arr[j]) {
					dp[i] = Math.max(dp[i], dp[j]+1);  // 지금까지 찾은 최고의 길의 수, j뒤에 붙였을 때의 최고의 길의 수
				}
			}
			answer = Math.max(answer, dp[i]);
		}
		
		System.out.println(answer);
	}
}
