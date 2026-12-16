package leetcode;

public class Solution11 {

    class Solution {
        public int maxArea(int[] height) {
            int left = 0;
            int right = height.length - 1;
            int max = 0;

            while (left < right) {
                int h = Math.min(height[left], height[right]);   // 낮은 쪽이 높이를 결정
                int area = h * (right - left);
                max = Math.max(max, area);

                if (height[left] < height[right]) {
                    left++;          // 낮은 쪽 이동
                } else {
                    right--;         // 오른쪽이 낮거나 같으면 오른쪽 이동
                }
            }
            return max;
        }
    }
}
