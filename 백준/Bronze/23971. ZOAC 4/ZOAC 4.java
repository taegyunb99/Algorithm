import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int H = Integer.parseInt(st.nextToken());
		int W = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int wCnt = 0;
		for (int i=0; i<W; i+=M+1) {
			wCnt++;
		}
		
		int hCnt = 0;
		for (int i=0; i<H; i+=N+1) {
			hCnt++;
		}
		
		int answer = wCnt * hCnt;
		System.out.println(answer);
	}
}
