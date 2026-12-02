import java.util.*;
class Solution {
    public long solution(int[] sequence) {
        long answer = 0;
        int n = sequence.length;
        long[] a = new long[n];
        long[] b = new long[n];
        for(int i = 0; i<n; i++){
            if(i%2==0){
                a[i] = (long)sequence[i]*(-1);
                b[i] = (long)sequence[i];
            }else{
                a[i] = (long)sequence[i];
                b[i] = (long)sequence[i]*(-1);
            }
        }
        for(int i = 1; i<n; i++){
            a[i]=Math.max(a[i], a[i]+a[i-1]);
            b[i]=Math.max(b[i], b[i]+b[i-1]);
        }
        Arrays.sort(a);
        Arrays.sort(b);
        
        return Math.max(a[n-1], b[n-1]);
    }
}