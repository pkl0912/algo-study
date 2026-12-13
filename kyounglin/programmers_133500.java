import java.util.*;

class Solution {
    static List<Integer>[] graph;
    static int[][] dp;
    public int solution(int n, int[][] lighthouse) {
        int answer = 0;
        dp = new int[n+1][2];
        graph = new ArrayList[n+1];
        
        for(int i = 1; i<=n; i++){
            graph[i] = new ArrayList<>();
        }
        
        for(int[] light: lighthouse){
            int a = light[0];
            int b = light[1];
            graph[a].add(b);
            graph[b].add(a);
        }
        
        dfs(1, 0);
        answer=Math.min(dp[1][0], dp[1][1]);
        
        return answer;
    }
    public void dfs(int node, int parent){
        dp[node][0] = 0;
        dp[node][1] = 1;
        
        for(int child: graph[node]){
            if(child==parent) continue;
            
            dfs(child, node);
            
            dp[node][0]+=dp[child][1];
            dp[node][1]+=Math.min(dp[child][0], dp[child][1]);
        }
    }
}