import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        // jobs 2차원 배열: [요청 시각, 소요 시간]
        // 요청 시각을 기준으로 정렬
        Arrays.sort(jobs, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        
        /* 
         * 대기 큐
         * {작업 번호, 요청 시각, 소요 시간}
         * 우선순위:
            1. 소요 시간이 짧은 것
            2. 요청 시각이 빠른 것
            3. 작업 번호가 작은 것
         * 하드디스크는 작업을 한 번 시작하면 작업을 마칠 때까지 그 작업만 수행
         */
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[2] != b[2]) {
                return Integer.compare(a[2], b[2]);
            } else if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            } else {
                return Integer.compare(a[0], b[0]);
            }
        });
        
        int idx = 0;          // 아직 pq에 넣지 않은 jobs 인덱스
        int currTime = 0;     // 현재 시각
        int totalTime = 0;    // 요청 ~ 종료까지 걸린 시간의 총합
        int finished = 0;     // 처리 완료한 작업 개수
        
        while (finished < jobs.length) {
            // 현재 시각까지 요청된 작업들을 모두 pq에 추가
            while (idx < jobs.length && jobs[idx][0] <= currTime) {
                int reqTime = jobs[idx][0];
                int needTime = jobs[idx][1];

                pq.offer(new int[] {
                    idx,       // 작업 번호(0~)
                    reqTime,
                    needTime
                });

                idx++;
            }

            // 현재 대기 중인 작업이 있는 경우
            if (!pq.isEmpty()) {
                int[] curr = pq.poll();

                int currReqTime = curr[1];
                int currNeedTime = curr[2];

                // 해당 작업을 끝낼 때까지 시간 증가
                currTime += currNeedTime;

                // 요청 시각부터 종료 시각까지 걸린 시간
                totalTime += currTime - currReqTime;

                finished++;
            }

            // 현재 처리할 작업이 하나도 없다면
            else {
                // 다음 작업의 요청 시각까지 바로 이동
                currTime = jobs[idx][0];
            }
        }
        
        int ans = totalTime / jobs.length;
        return ans;
    }
}