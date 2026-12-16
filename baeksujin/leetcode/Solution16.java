package leetcode;

import java.util.Arrays;

public class Solution16 {

    class Solution {
        public int threeSumClosest(int[] nums, int target) {

            // 3개의 sum 조합중 가장 target과 근접한것
            Arrays.sort(nums);
            int n = nums.length;
            int closest = nums[0] + nums[1] + nums[2];
            for(int i=0; i<n-2; i++){

                int j=i+1;
                int k=n-1;
                while(j<k){
                    int threeSum = nums[i] + nums[j] + nums[k];
                    int abs = Math.abs(threeSum - target);
                    if(target < threeSum){
                        k--;
                    }else{
                        j++;
                    }

                    if(abs==0){
                        return threeSum;
                    }
                    if (Math.abs(threeSum - target) < Math.abs(closest - target)) {
                        closest = threeSum;
                    }
                }


            }

            return closest;
        }
    }
}
