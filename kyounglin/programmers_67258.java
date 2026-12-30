import java.util.*;
class Solution {
    public int[] solution(String[] gems) {
        Set<String> set = new HashSet<>();
        for(String gem: gems){
            set.add(gem);
        }
        int n = set.size();
        System.out.println(n);
        int lt = 0;
        int rt = 0;
        int len = 1;
        
        Map<String, Integer> map = new HashMap<>();
        map.put(gems[0], 1);
        
        int a = 0;
        int b = 0;
        int min = Integer.MAX_VALUE;
        while(lt<=rt && rt<gems.length){
            if(map.size()==n){
                if(min>rt-lt){
                    a = lt+1;
                    b = rt+1;
                    min = rt-lt;
                }
                                
            }
            if(lt!=rt && map.getOrDefault(gems[lt], 0)>1){
                int num = map.getOrDefault(gems[lt], 0);
                int cnt = map.get(gems[lt]);
                map.put(gems[lt], cnt-1);
                lt++;
                
            }else if(rt+1<gems.length){
                rt++;
                map.put(gems[rt], map.getOrDefault(gems[rt], 0)+1);
            }else{
                break;
            }
        }
        return new int[]{a, b};
         
    }
}