/*
 * [문제 정보] 스킬트리 (Level 2)
 * [사용 알고리즘] 문자열 탐색, 인덱스 비교
 *
 * [풀이 핵심]
 * 1. skill에 포함되지 않은 스킬은 선행 순서와 관계없으므로 검사에서 제외한다.
 * 2. 각 스킬트리를 확인할 때 idx를 0으로 초기화하고,
 *    현재 배워야 하는 선행 스킬의 위치를 가리키도록 한다.
 * 3. 스킬트리의 각 문자가 skill에 포함되어 있다면
 *    skill.indexOf(c)를 이용해 해당 스킬의 선행 순서 위치를 확인한다.
 * 4. 현재 스킬의 위치가 idx와 다르면 아직 배워야 할 이전 스킬을 건너뛴 것이므로
 *    해당 스킬트리를 불가능한 경우로 처리한다.
 * 5. 현재 배워야 할 스킬과 일치하면 idx를 증가시켜
 *    다음으로 배워야 할 선행 스킬을 가리키도록 한다.
 * 6. 스킬트리를 끝까지 확인했을 때 순서를 위반하지 않았다면
 *    가능한 스킬트리의 개수를 증가시킨다.
 *
 * [시간 복잡도]
 * O(T * L * S)
 * - T는 skill_trees의 개수, L은 각 스킬트리의 최대 길이,
 *   S는 skill의 길이이다.
 * - 각 문자를 확인할 때 skill.indexOf(c)가 최대 O(S)만큼 탐색하므로
 *   전체 시간 복잡도는 O(T * L * S)이다.
 */
import java.util.*;

class Solution {
    public int solution(String skill, String[] skill_trees) {
        // skill에 없다면 순서 상관 없음
        
        int cnt = 0;  // 가능한 스킬트리 개수
        boolean isAble;  // 현재 스킬 트리 가능 여부
        
        for (String s : skill_trees) {
            int idx = 0;  // 현재 배워야 할 스킬의 인덱스, 0으로 초기화
            isAble = true;
            
            for (char c : s.toCharArray()) {
                int currIdx = skill.indexOf(c);
                
                // 없는 스킬이면 skip
                if (currIdx == -1) continue;
                
                // 현재 배워야 할 스킬이 아닌 경우
                if (currIdx != idx) {
                    isAble = false;
                    break;
                }
                
                idx++;
            }
            
            if (isAble) cnt++;
        }
        
        return cnt;
    }
}