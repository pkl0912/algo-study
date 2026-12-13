package leetcode;

public class Solution303 {

    class NumArray {

        private int[] prefix; // i개의 합

        public NumArray(int[] nums) {


            int n = nums.length;
            prefix = new int[n+1];
            // prefix를 만들어서 필드에 저장
            prefix[1] = nums[0];
            for(int i=1; i<n; i++){
                prefix[i+1] = nums[i] + prefix[i];
            }
        }

        public int sumRange(int left, int right) {

            // 2,0일때는
            // dp[3] : (0포함)4개의 합(0,0해당 값,1해당값,2해당값) - dp[0] : 0 -> 0,1,2 index의 value 모두 존재

            return prefix[right+1] - prefix[left];


        }
    }

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */

}
