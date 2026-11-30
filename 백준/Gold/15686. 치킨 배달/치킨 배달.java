import java.io.*;
import java.util.*;

public class Main {

    static int N, M;

    static int[][] homes;
    static int[][] chickens;

    static int homeCnt;
    static int chickCnt;

    static boolean[] selected;

    static int answer = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        int[][] city = new int[N + 1][N + 1];

        homes = new int[2 * N][2];
        chickens = new int[13][2];

        homeCnt = 0;
        chickCnt = 0;

        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 1; j <= N; j++) {
                city[i][j] = Integer.parseInt(st.nextToken());

                if (city[i][j] == 1) {
                    homes[homeCnt][0] = i;
                    homes[homeCnt][1] = j;
                    homeCnt++;
                }

                if (city[i][j] == 2) {
                    chickens[chickCnt][0] = i;
                    chickens[chickCnt][1] = j;
                    chickCnt++;
                }
            }
        }

        selected = new boolean[chickCnt];

        selectChicken(0, 0);

        System.out.println(answer);
    }

    private static void selectChicken(int start, int cnt) {

        // 치킨집 M개를 선택한 경우
        if (cnt == M) {
            calculateDistance();
            return;
        }

        // 치킨집 조합 만들기
        for (int i = start; i < chickCnt; i++) {
            selected[i] = true;

            selectChicken(i + 1, cnt + 1);

            selected[i] = false;
        }
    }

    private static void calculateDistance() {
        int totalDist = 0;

        // 각 집마다
        for (int h = 0; h < homeCnt; h++) {
            int hR = homes[h][0];
            int hC = homes[h][1];

            int minDist = Integer.MAX_VALUE;

            // 선택된 치킨집들과의 거리 확인
            for (int c = 0; c < chickCnt; c++) {
                if (!selected[c]) continue;

                int cR = chickens[c][0];
                int cC = chickens[c][1];

                int dist = Math.abs(hR - cR)
                         + Math.abs(hC - cC);

                minDist = Math.min(minDist, dist);
            }

            totalDist += minDist;
        }

        answer = Math.min(answer, totalDist);
    }
}