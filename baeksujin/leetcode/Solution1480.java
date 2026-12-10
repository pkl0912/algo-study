package leetcode;

public class Solution1480 {

    class Solution {
        public int[] runningSum(int[] nums) {

            // 누적합

            // init
            int n = nums.length;
            int[] sum = new int[n];
            sum[0] = nums[0];

            for(int i=1; i<n; i++){
                sum[i] = sum[i-1] + nums[i]; // 현재값 + 이전까지의 누적합(메모이제이션 활용)
            }

            return sum;

        }
    }
}
