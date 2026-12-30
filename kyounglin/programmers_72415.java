import java.util.*;

class Solution {
    int[] dx = {-1, 0, 1, 0};
    int[] dy = {0, -1, 0, 1};

    public int solution(int[][] board, int r, int c) {
        int pairs = 0;

        // 카드 종류 개수 확인
        boolean[] exist = new boolean[7];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] != 0) {
                    exist[board[i][j]] = true;
                }
            }
        }

        for (int i = 1; i <= 6; i++) {
            if (exist[i]) pairs++;
        }

        return dfs(board, r, c, pairs);
    }

    // 카드 제거 순서를 결정하는 DFS
    public int dfs(int[][] board, int r, int c, int remain) {

        // 모든 카드 제거
        if (remain == 0) {
            return 0;
        }

        int min = Integer.MAX_VALUE;

        // 카드 종류 탐색
        for (int num = 1; num <= 6; num++) {

            int[][] pos = new int[2][2];
            int idx = 0;

            // 해당 카드의 두 위치 찾기
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == num) {
                        pos[idx][0] = i;
                        pos[idx][1] = j;
                        idx++;
                    }
                }
            }

            // 해당 카드가 없으면 다음 카드
            if (idx == 0) continue;

            int x1 = pos[0][0];
            int y1 = pos[0][1];

            int x2 = pos[1][0];
            int y2 = pos[1][1];

            // 첫 번째 카드 → 두 번째 카드
            int cost1 = bfs(board, r, c, x1, y1);
            int cost2 = bfs(board, x1, y1, x2, y2);

            // 두 카드 제거
            board[x1][y1] = 0;
            board[x2][y2] = 0;

            int result = cost1 + 1 + cost2 + 1
                    + dfs(board, x2, y2, remain - 1);

            min = Math.min(min, result);

            // 원상 복구
            board[x1][y1] = num;
            board[x2][y2] = num;


            // 두 번째 카드 → 첫 번째 카드
            cost1 = bfs(board, r, c, x2, y2);
            cost2 = bfs(board, x2, y2, x1, y1);

            board[x1][y1] = 0;
            board[x2][y2] = 0;

            result = cost1 + 1 + cost2 + 1
                    + dfs(board, x1, y1, remain - 1);

            min = Math.min(min, result);

            // 원상 복구
            board[x1][y1] = num;
            board[x2][y2] = num;
        }

        return min;
    }

    // 현재 위치에서 목표 위치까지 최소 이동 횟수
    public int bfs(int[][] board, int sx, int sy, int ex, int ey) {

        Queue<int[]> q = new LinkedList<>();

        int[][] visited = new int[4][4];

        for (int i = 0; i < 4; i++) {
            Arrays.fill(visited[i], -1);
        }

        q.add(new int[]{sx, sy});
        visited[sx][sy] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int x = cur[0];
            int y = cur[1];

            if (x == ex && y == ey) {
                return visited[x][y];
            }

            // 1. 일반 방향키 이동
            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || nx >= 4 || ny < 0 || ny >= 4) {
                    continue;
                }

                if (visited[nx][ny] == -1) {
                    visited[nx][ny] = visited[x][y] + 1;
                    q.add(new int[]{nx, ny});
                }
            }

            // 2. Ctrl + 방향키 이동
            for (int i = 0; i < 4; i++) {
                int nx = x;
                int ny = y;

                while (true) {
                    int tx = nx + dx[i];
                    int ty = ny + dy[i];

                    // 보드 끝에 도달하면 정지
                    if (tx < 0 || tx >= 4 || ty < 0 || ty >= 4) {
                        break;
                    }

                    nx = tx;
                    ny = ty;

                    // 카드가 있으면 정지
                    if (board[nx][ny] != 0) {
                        break;
                    }
                }

                if (visited[nx][ny] == -1) {
                    visited[nx][ny] = visited[x][y] + 1;
                    q.add(new int[]{nx, ny});
                }
            }
        }

        return -1;
    }
}