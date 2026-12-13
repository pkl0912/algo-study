package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution739 {

    // 현재를 기준으로하여, 다음 온도가 현재보다 높아지는 시점(기다려야하는 시간)

    class Solution {
        public int[] dailyTemperatures(int[] temperatures) {


            //for -> for 2차원 배열로 가능하지만 시간복잡도 O(N^2)
            // stack에 들어있는 index로 dif를 계산해야 기다리는 시간을 구할 수 있습니다

            // init
            int n = temperatures.length;
            int[] result = new int[n]; // result size 고정
            Deque<Integer> stack = new ArrayDeque<>();

            stack.push(0);

            for(int i=1; i<n; i++){

                int value = temperatures[i];

                while(!stack.isEmpty() &&  value > temperatures[stack.peek()]){ // 온도가 높아지는 순간
                    int popIndex = stack.pop();
                    int waitTime =  i - popIndex;
                    result[popIndex] = waitTime;
                }

                stack.push(i);

            }

            return result;

        }
    }
}
