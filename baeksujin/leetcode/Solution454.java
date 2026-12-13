package leetcode;

import java.util.HashMap;
import java.util.Map;

public class Solution454 {

    class Solution {
        public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {

            // Map key : sum , value : count(빈도수)

            Map<Integer, Integer> sumCount = new HashMap<>(); // key: 합, value: 등장 횟수

            for (int a : nums1) {
                for (int b : nums2) {
                    int sum = a + b;
                    sumCount.put(sum, sumCount.getOrDefault(sum, 0) + 1);
                }
            }

            int answer =0;
            for(int c: nums3){
                for(int d : nums4){
                    int sum = c + d;
                    sum = sum * (-1);
                    Integer count = sumCount.get(sum);
                    if(count!=null){
                        answer += count;
                    }
                }
            }

            return answer;

        }
    }
}
