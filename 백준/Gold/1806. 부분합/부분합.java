import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int S = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		int[] arr = new int[N];
		for (int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		int maxValue = Integer.MAX_VALUE;
		int minLen = maxValue;
		
		int left = 0;
		int sum = 0;
		
		for (int right = 0; right < N; right++) {
			sum += arr[right];
			if (sum < S) {
				continue;
			}else {
				minLen = Math.min(minLen, right-left+1);
				while (true) {
					sum -= arr[left];
					left++;
					if (sum >= S) {
						minLen = Math.min(minLen, right-left+1);
					}else {
						break;
					}
					
				}
			}
		}
		
		if (minLen == maxValue) minLen = 0;
		
		System.out.println(minLen);
	}
}