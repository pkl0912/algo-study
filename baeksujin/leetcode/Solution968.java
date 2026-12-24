package leetcode;

public class Solution968 {

    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode() {}
     *     TreeNode(int val) { this.val = val; }
     *     TreeNode(int val, TreeNode left, TreeNode right) {
     *         this.val = val;
     *         this.left = left;
     *         this.right = right;
     *     }
     * }
     */

    /**
     state
     0. 리프노드 (감시받지 못함)
     1. 카메라를 두어야함.
     2. 카메라로 감시 받음.
     */

    public class TreeNode {
          int val;
          TreeNode left;
          TreeNode right;
          TreeNode() {}
          TreeNode(int val) { this.val = val; }
          TreeNode(int val, TreeNode left, TreeNode right) {
              this.val = val;
              this.left = left;
             this.right = right;
         }
    }


    class Solution {
        int answer = 0;

        public int minCameraCover(TreeNode root) {
            int state = dfs(root);
            // TODO 1. 루트가 상태 0으로 끝났다면? -> +1을 해서 root에 설치
            if(state == 0){
                answer +=1;
            }
            return answer;
        }

        // 0: 감시 못 받음, 1: 카메라 있음, 2: 감시받음
        int dfs(TreeNode node) {
            // TODO 2. node가 null이면 어떤 상태를 반환할까?
            if(node == null){
                return 2;
            }


            int left = dfs(node.left);
            int right = dfs(node.right);

            // TODO 3. 만든 규칙을 우선순위대로 옮기기
            if(left == 0 || right == 0){ // leaf노드가 둘중 하나라도 존재한다면 그곳에는 카메라 설치필요
                answer +=1;
                return 1;
            }else if( left == 1 || right == 1 ){ // 자식 둘중 하나라도 카메라가있다면 카메라 설치필요없음
                return 2;
            }else{ // 카메라가 없는 경우 ( 자식이 둘다 감시받거나 둘다 아예 카메라가 없는 경우)
                return 0; // 그때 부모노드는 leaf와 동일한 역할.
            }
        }
    }
}
