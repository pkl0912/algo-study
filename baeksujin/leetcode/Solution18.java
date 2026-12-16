package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution18 {

    class Solution {
        public List<List<Integer>> fourSum(int[] nums, int target) {

            List<List<Integer>> result = new ArrayList<>();
            Arrays.sort(nums);
            int n = nums.length;

            for(int i=0; i<=n-4; i++){

                if( i>0 && nums[i] == nums[i-1]){
                    continue; // 중복된 조합 제거
                }
                for(int j=i+1; j<=n-3; j++){

                    if(j> i+1 && nums[j] == nums[j-1]){
                        continue; // 중복된 조합 제거
                    }
                    int left = j+1;
                    int right = n-1;

                    while(left < right){

                        long sum = (long)nums[i] + nums[j] + nums[left] + nums[right];
                        if(sum < target){
                            left++;
                        }else if( sum > target){
                            right--;
                        }else{
                            result.add(List.of(nums[i], nums[j], nums[left], nums[right]));
                            left++;
                            right--;
                            while (left < right && nums[left] == nums[left - 1]) left++;
                            while (left < right && nums[right] == nums[right + 1]) right--;
                        }
                    }
                }
            }

            return result;
        }
    }
}
