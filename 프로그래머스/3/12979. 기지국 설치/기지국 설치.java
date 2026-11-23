/*
 * [문제 정보] 기지국 설치 (Level 3)
 * [사용 알고리즘] 그리디, 구간 계산
 *
 * [풀이 핵심]
 * 1. 아파트 수 n이 최대 2억이므로 모든 아파트를 배열로 만들어
 *    전파 도달 여부를 직접 표시하지 않고, 전파가 닿지 않는 연속 구간의 길이만 계산한다.
 * 2. stations가 오름차순으로 주어지므로 왼쪽부터 기존 기지국의 전파 범위를 확인하면서
 *    이전 전파 범위가 끝난 다음 위치인 left와 현재 기지국의 전파 시작 위치 사이의 빈 구간을 구한다.
 * 3. 기지국 하나는 현재 위치를 포함해 좌우 w만큼 전파를 전달하므로
 *    한 번에 최대 2 * w + 1개의 아파트를 커버한다.
 * 4. 길이가 currLen인 빈 구간을 채우기 위해 필요한 기지국 수는
 *    (currLen + range - 1) / range로 올림 계산한다.
 * 5. 기존 기지국의 전파 범위가 이어지거나 겹치는 경우에는 별도의 기지국을 추가하지 않고,
 *    다음으로 확인할 위치만 현재 전파 범위 이후로 이동한다.
 * 6. 모든 기존 기지국을 확인한 뒤에도 마지막 기지국 이후부터 n번 아파트까지
 *    전파가 닿지 않는 구간이 남아 있다면 동일한 방식으로 필요한 기지국 수를 추가한다.
 *
 * [시간 복잡도]
 * O(S)
 * - S는 기존 기지국의 개수이며, 정렬되어 있는 stations를 한 번만 순회한다.
 * - 각 기지국마다 상수 시간의 계산만 수행하므로 전체 시간 복잡도는 O(S)이다.
 */
import java.util.*;

class Solution {
    public int solution(int n, int[] stations, int w) {
        // n: 아파트의 개수 (~2억, 자연수)
        // station: 기지국이 설치된 아파트의 번호 배열(~1만, 오름차순 정렬됨)
        // 5G 기지국의 전파 도달 범위(~1만)
        
        int currLen = 0;  // 전파가 닿지 않는 연속된 범위의 길이
        int left = 1;     // 전파가 닿지 않는 왼쪽 위치
        int cnt = 0;      // 추가로 증설한 기지국의 개수
        
        int range = 2 * w + 1;  // w일 때, 전파 가능한 범위
        for (int currApt : stations) {
            if (left >= currApt - w) {
                left = currApt + w + 1;
                continue;
            }
            
            currLen = (currApt - w) - left;
            
            // cnt += (int) Math.ceil((float) currLen / range);
            cnt += (currLen + range - 1) / range;
            
            left = currApt + w + 1;
        }
        
        if (left <= n) {
            currLen = n - left + 1;
            cnt += (int) Math.ceil((float) currLen / range);
        }
        
        return cnt;
    }
}