import java.util.*;

class Solution {
    List<int[]>[] graph;

    public int solution(int n, int s, int a, int b, int[][] fares) {
        graph = new ArrayList[n+1];
        
        for(int i = 0; i<n+1; i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] fare: fares){
            int start = fare[0];
            int end = fare[1];
            int c = fare[2];
            graph[start].add(new int[]{end, c});
            graph[end].add(new int[]{start, c});
        }
        
        int[] arrS = dijkstra(s, n);
        int[] arrA = dijkstra(a, n);
        int[] arrB = dijkstra(b, n);
        int answer = Integer.MAX_VALUE;
        
        for(int i = 1; i<=n; i++){
            answer = Math.min(answer, arrS[i]+arrA[i]+arrB[i]);
        }
        return answer;
    }
    public int[] dijkstra(int start, int n){
        int[] arr = new int[n+1];
        Arrays.fill(arr, Integer.MAX_VALUE);
        arr[start] = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[1]-b[1]);
        pq.add(new int[]{start,0});
        
        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            for(int[] next: graph[cur[0]]){
                if(arr[next[0]]>arr[cur[0]]+next[1]){
                    arr[next[0]] = Math.min(arr[next[0]], arr[cur[0]]+next[1]);
                    pq.add(new int[]{next[0], arr[next[0]]});
                }
                
            }
        }
        return arr;
        
        
    }
}
