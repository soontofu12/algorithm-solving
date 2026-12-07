import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int C = Integer.parseInt(st.nextToken());
		
		int[] house = new int[N];  // 집 좌표(0~10억)
		for (int i = 0; i < N; i++) {
			house[i] = Integer.parseInt(br.readLine());
		}
		
		Arrays.sort(house);
		
		// 가장 인접한 두 공유기 사이의 거리를 이분 탐색으로 계산
		int left = 1; // 인접한 두 공유기 사이의 거리의 최솟값은 1
		int right = house[N-1] - house[0];
		
		int ans = 0;
		
		while (left <= right) {
			int mid = (left + right) / 2;
			
			int cnt = 1;  // 0번째 집에 설치하는 것으로 시작
			int lastLoc = house[0];  // 마지막으로 설치한 위치
			
			for (int i = 1; i < N; i++) {
				if (house[i] - lastLoc >= mid) {
					cnt++;
					lastLoc = house[i];	
				}
			}
			
			if (cnt >= C) {  // 예정보다 많거나 같다면
				ans = mid;
				left = mid + 1;  // left를 이동해 거리를 늘림
			}else {
				right = mid - 1;  // 예정보다 적다면 right를 이동해 거리를 줄임
			}
		}
		
		System.out.println(ans);
	}
}