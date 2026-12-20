package Topics.Stack;

import java.util.Arrays;
import java.util.Stack;

public class LC907SumOfSubarrayMinimums {

    public static void main(String[] args) {
        int[] t = new int[]{4, 8, 5, 2, 25};
        int[] smt = new int[]{4,5,2,10,8};
//        System.out.println(Arrays.toString(findNSE(t)));
        System.out.println(Arrays.toString(findPSE(smt)));
        int[] t1 = new int[]{3,1,2,4};
        System.out.println(sumSubarrayMins(t1));

    }

    public static int sumSubarrayMins(int[] arr) {
        int[] pse = findPSE(arr);
        int[] nse = findNSE(arr);
        int mod = (int)1e9+7;
        int n = arr.length;
        int sum = 0;
        for(int i=0;i<n;i++){
            int left = i - pse[i];
            int right = nse[i] - i;
            long countFreq = left*right*1L;
            int val = ((int)countFreq*arr[i])%mod;
            sum = (sum+val)%mod;
        }
        return sum;
    }


    public static int[] findNSE(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] ans = new int[n];
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && arr[stack.peek()]>=arr[i]) stack.pop();
            if(stack.isEmpty()) ans[i] = n;
            else ans[i] = stack.peek();
            stack.push(i);
        }
        return ans;
    }

    public static int[] findPSE(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && arr[stack.peek()]>=arr[i]) stack.pop();
            if(stack.isEmpty()) ans[i] = -1;
            else ans[i] = stack.peek();
            stack.push(i);
        }
        return ans;
    }
}
