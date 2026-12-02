import java.util.*;

class Solution {
    public int solution(int[] numbers, int target) {
        int n = numbers.length;
        int offset = 1000;
        int[][] dp = new int[n+1][2001];
        dp[0][offset] = 1;
        for(int i = 0; i<n; i++){
            int num = numbers[i];
            for(int sum = -1000; sum<1000; sum++){
                int count = dp[i][sum+offset];
                if(count==0) continue;
                dp[i+1][sum+num+offset]+=count;
                dp[i+1][sum-num+offset]+=count;
            }
        }
        return dp[n][target+offset];
    }
}