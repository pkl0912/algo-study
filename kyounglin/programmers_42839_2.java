import java.util.*;

class Solution {
    public Set<Integer> set = new HashSet<>();
    public int answer = 0;
    public int solution(String numbers) {
        int n = numbers.length();
        for(int len = 1; len<=n; len++){
            StringBuilder sb = new StringBuilder();
            int cnt = 0;
            dfs(len, numbers, new boolean[n], "");
        }
        return set.size();
    }
    public void dfs(int len, String numbers, boolean[]visited, String current){
        if(current.length()==len){
            if(isPrime(Integer.parseInt(current))){
                set.add(Integer.parseInt(current));
            }
            return;
        }
        for(int i = 0; i<numbers.length(); i++){
            if(!visited[i]){
                visited[i] = true;
                dfs(len, numbers, visited, current+numbers.charAt(i));
                visited[i] = false;
            }
        }
        
    }
    public boolean isPrime(int num){
        if(num < 2) return false;
        for(int i = 2; i*i<=num; i++){
            if(num%i==0) return false;
        }
        return true;
        
    }
   
}