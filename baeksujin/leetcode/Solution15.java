package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution15 {

    class Solution {
        public List<List<Integer>> threeSum(int[] nums) {

            List<List<Integer>> threeSum = new ArrayList<>();
            Arrays.sort(nums); // 오름차순 정렬
            // sum이 0이 되는 3개합의 조합. 중복제거
            int n = nums.length;
            for(int i=0; i<n-2; i++){
                int a = nums[i];
                // 2개의 조합의 합이 -a가 되는지 확인
                // two sum
                int j=i+1;
                int k=nums.length-1;
                // 중복제거
                if(i>=1 && nums[i] == nums[i-1]){
                    continue;
                }
                while(j<k){
                    int target = (-1)*a;
                    int sum = nums[j] + nums[k];
                    if( sum > target ){ // 큰 경우
                        k--;
                    }else if(sum < target){
                        j++;
                    }else{
                        List<Integer> three = new ArrayList<>();
                        three.add(nums[i]);
                        three.add(nums[j]);
                        three.add(nums[k]);
                        threeSum.add(three);
                        int usedJ = nums[j];   // 방금 쓴 j 값
                        int usedK = nums[k];   // 방금 쓴 k 값

                        while (j < k && nums[j] == usedJ) j++;   // 같은 값이면 계속 오른쪽으로
                        while (j < k && nums[k] == usedK) k--;   // 같은 값이면 계속 왼쪽으로
                    }

                }


            }

            return threeSum;
        }
    }
}
