package programmers;
import java.util.*;
public class Solution133500 {


    class Solution {
        List<Integer>[] graph;
        int answer = 0;

        public int solution(int n, int[][] lighthouse) {
            graph = new ArrayList[n + 1];
            // 1. 리스트 초기화 후 뱃길을 양방향으로 담기
            for(int i=0; i<n+1; i++){
                graph[i] = new ArrayList();
            }
            for(int[] link : lighthouse){
                graph[link[0]].add(link[1]);
                graph[link[1]].add(link[0]);
            }

            // System.out.println(Arrays.toString(graph));


            dfs(1, 0);   // 1번을 루트로, 부모는 없으니 0
            return answer;
        }

        // node가 켜졌으면 true, 꺼졌으면 false를 반환
        boolean dfs(int node, int parent) {
            boolean on = false;   // 리프는 끄고 시작

            for (int next : graph[node]) {
                // 2. 부모로 되돌아가지 않기
                if(next == parent){
                    continue;
                }
                // 3. 자식의 결과를 받아서 on 정하기
                if(!dfs(next, node)){
                    on = true;
                }
            }

            // 4. 켜졌다면 개수 세기
            if(on){
                answer+=1;
            }

            return on;
        }
    }
}
