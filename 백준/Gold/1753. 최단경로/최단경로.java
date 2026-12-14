import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int V = Integer.parseInt(st.nextToken());  // 정점의 개수
		int E = Integer.parseInt(st.nextToken());  // 간선의 개수
		int K = Integer.parseInt(br.readLine());   // 시작 정점
		
		// graph[a] = a에서 출발하는 간선들
		List<int[]>[] graph = new ArrayList[V+1];
		for (int i = 1; i <= V; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for (int i = 0; i < E; i++) {
			st = new StringTokenizer(br.readLine());
			
			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());
			
			graph[u].add(new int[] {v, w});  // u -> v, 가중치 w
		}
		
		// INF를 정수 최댓값으로 지정
		int INF = Integer.MAX_VALUE;

        // 시작점 K에서 각 정점까지의 최단 거리
        int[] dist = new int[V + 1];
        Arrays.fill(dist, INF);

        dist[K] = 0;  // 시작 정점은 0으로 출력해야 함

        // {현재 정점, 시작점에서 현재 정점까지의 누적 거리}
        // 누적 거리 기준 오름차순
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        pq.offer(new int[]{K, 0});  // 시작 지점 입력

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int currNode = curr[0];
            int currDist = curr[1];

            // 이미 더 짧은 경로가 발견된 오래된 pq 데이터라면 무시
            if (currDist > dist[currNode]) continue;

            // 현재 정점에서 갈 수 있는 모든 간선 확인
            // edge = {v, w}
            for (int[] edge : graph[currNode]) {
                int nextNode = edge[0];
                int weight = edge[1];

                int nextDist = currDist + weight;

                // 더 짧은 경로를 발견한 경우
                if (nextDist < dist[nextNode]) {
                    dist[nextNode] = nextDist;

                    pq.offer(new int[]{nextNode, nextDist});
                }
            }
        }
        
        // V가 최대 20000번이므로 StringBuilder로 정답 출력
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= V; i++) {
            if (dist[i] == INF) {
                sb.append("INF");
            } else {
                sb.append(dist[i]);
            }

            sb.append("\n");
        }

        System.out.print(sb);
	}
}