package Topics.Stack;

import java.util.Stack;

public class LC2104SumOfSubarrayRanges {

    public static void main(String[] args) {
        System.out.println();
    }

    //noob
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
        long ans = 0;
        for(int l=0;l<n;l++){
            int lo = arr[l] ,hi = arr[l];
            for(int r=l+1;r<n;r++){
                lo = Math.min(lo,arr[r]);
                hi = Math.max(hi,arr[r]);
                ans+=hi-lo;
            }
        }
        return ans;
    }


    public long subArrayRangesOptimal(int[] arr){
        int n = arr.length;
        long ans = 0;
        Stack<Integer> low = new Stack<>();
        Stack<Integer> high = new Stack<>();
        for(int r=0;r<=n;r++){
            while(!high.isEmpty() && (r==n || arr[high.peek()]<=arr[r])){
                int i = high.pop();
                int left = high.isEmpty()?-1:high.peek();
                ans+= (long) arr[i]  * (i-left) * (r-i);
            }

            while(!low.isEmpty() && (r==n || arr[low.peek()]>=arr[r])){
                int i = low.pop();
                int left = low.isEmpty()?-1:low.peek();
                ans-= (long) arr[i] * (i-left) * (r-i);
            }
            if(r<n){
                low.push(r);
                high.push(r);
            }
        }
        return ans;
    }

}
