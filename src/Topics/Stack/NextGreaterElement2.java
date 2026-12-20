package Topics.Stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement2 {


    public static void main(String[] args) {
        int[] t = new int[]{3, 10, 4, 2, 1, 2, 6, 1, 7, 2, 9};
        System.out.println(Arrays.toString(nextGreaterElements(t)));
    }

    public static int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] ans =new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=(2*n)-1;i>=0;i--){
            while(!stack.isEmpty() && arr[stack.peek()%n]<=arr[i%n]) stack.pop();
            if(i<n){
                if(stack.isEmpty()) ans[i%n] = -1;
                else ans[i%n] = arr[stack.peek()%n];
            }
            stack.push(i);
        }
        return ans;
    }
}
