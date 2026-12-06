import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;


public class baekjoon2572 {
    public static class Pair{
        int to;
        String color;

        public Pair(int to, String color){
            this.to = to;
            this.color = color;
        }
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String[] card = br.readLine().split(" ");

        String[] input = br.readLine().split(" ");
        int m = Integer.parseInt(input[0]);
        int k = Integer.parseInt(input[1]);

        List<Pair>[] arr = new ArrayList[n+1];
        for(int i = 0; i<n+1; i++){
            arr[i] = new ArrayList<>();
        }
        
        for(int i = 0; i<k; i++){
            String[] edge = br.readLine().split(" ");

            int from = Integer.parseInt(edge[0]);
            int to = Integer.parseInt(edge[1]);
            String color = edge[2];
            arr[from].add(new Pair(to, color));
            arr[to].add(new Pair(from, color));
        }

        int[][]dp = new int[n+1][m+1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE);
        }
        dp[0][1] = 0;

        
        for(int i = 0; i<n; i++){

            for(int j = 1; j<=m; j++){
                if(dp[i][j]==Integer.MIN_VALUE) continue;

                for(Pair pair: arr[j]){
                    int next = pair.to;
                    int score = pair.color.equals(card[i]) ? 10 : 0;

                    dp[i+1][next] = Math.max(dp[i+1][next], dp[i][j]+score);
                }

            }
        }
        int answer = 0;

        for (int j = 1; j <= m; j++) {
            answer = Math.max(answer, dp[n][j]);
        }

        System.out.println(answer);
    }

}
