import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		int[] less = new int[N];
		
		int sumAll = 0;   // 총 영상 시간(분)
		int maxLess = 0;  // 가장 긴 영상(분)
		
		for (int i = 0; i < N; i++) {
			less[i] = Integer.parseInt(st.nextToken());
			
			sumAll += less[i];
			maxLess = Math.max(maxLess, less[i]);
		}
		
		int left = maxLess;  // 블루레이의 최소 길이는 가장 긴 영상의 시간(분)
		int right = sumAll;  // 블루레이의 최대 길이는 모든 영상 시간의 합(분)
		int ans = sumAll;    // 블루레이의 최대 길이보다 작은 경우에 성립하지 않는다면 정답은 모든 영상 시간의 합(분)
		
		while (left <= right) {
			int mid = (left + right) / 2;
			
			int cnt = 1;
			int sum = 0;
			
			for (int i = 0; i < N; i++) {
				if (sum + less[i] > mid) {
					cnt++;
					sum = less[i];
				}else {
					sum += less[i];
				}
			}
			
			if (cnt <= M) {
				ans = mid;
				right = mid - 1;  // 더 적은 용량도 가능한지 확인
			}else {
				left = mid + 1;  // 더 많은 용량도 가능한지 확인
			}
		}
		
		System.out.println(ans);
	}
}