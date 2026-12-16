import java.util.*;

class Solution {
    public int solution(int[] stones, int k) {
        int answer = 0;
        
        int max = 0;
        for(int stone: stones){
            max = Math.max(max, stone);
        }
        
        int lt = 1; 
        int rt = max;
        int mid = 0;
        while(lt<=rt){
            mid = (lt+rt)/2;
            if(canJump(stones, mid, k)){
                answer = mid;
                lt = mid+1;
            }else{
                rt = mid-1;
            }
        }
        return answer;
    }
    public boolean canJump (int[] stones, int person, int k){
        int cnt = 0;
        for(int stone:stones){
            if(cnt==k) return false;
            if(stone<person){
                cnt++;
            }else{
                cnt = 0;
            }
        }
        if(cnt==k) return false;
        return true;
    }
}