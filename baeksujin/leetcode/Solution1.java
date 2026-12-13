package leetcode;

import java.util.HashMap;
import java.util.Map;

public class Solution1 {

    // 두개를 더했을 때 target이 나온다면 return
    class Solution {
        public int[] twoSum(int[] nums, int target) {

            // key . value

            Map<Integer, Integer> valueIndex = new HashMap<>(); // key : value / value : index

            for(int i=0; i<nums.length; i++){
                int n = nums[i];
                Integer diff = valueIndex.get(target-n);
                if(diff !=null){
                    return new int[]{diff, i};
                }

                valueIndex.put(n, i);
            }

            return new int[]{0,1};

        }
    }
}
