import java.util.*;

class Solution {
    public int solution(int[] numbers, int target) {
        int n = numbers.length;
        int[][] dp = new int[n+1][2001];
        int offset = 1000;
        dp[0][offset] = 1;
        for(int i = 0; i<n; i++){
            int num = numbers[i];
            for(int sum = -1000; sum<1000; sum++){
                int cnt = dp[i][offset+sum];
                if(cnt==0) continue;
                dp[i+1][offset+sum+num]+=cnt;
                dp[i+1][offset+sum-num]+=cnt;
            }
        }
        return dp[n][offset+target];
    }
}