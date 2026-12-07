import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());  // 지방의 수
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int[] arr = new int[N];  // 각 지방의 예산 요청
		int max = 0;
		
		for (int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			max = Math.max(max, arr[i]);
		}
		
		int M = Integer.parseInt(br.readLine());  // 총 예산
		
		int left = 0;
		int right = max;  // 예산 요청 최댓값을 지정
		
		int ans = 0;
		
		while (left <= right) {
			int mid = (left + right) / 2;  // 상한선
			int sum = 0;  // 예산 요청(<= 10만), N(<= 1만)
			
			for (int budget : arr) {
				sum += Math.min(budget, mid);
			}
			
			if (sum <= M) {
				ans = mid;
				left = mid + 1;
			}else {
				right = mid - 1;
			}
		}
		
		System.out.println(ans);
	}
}