package Topics.Stack;

import java.util.Arrays;
import java.util.Stack;

public class NextSmallerElement {

    public static void main(String[] args) {
        int[] t = new int[]{4, 8, 5, 2, 25};
        System.out.println(Arrays.toString(nextSmallerElements(t)));
    }

    public static int[] nextSmallerElements(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && arr[stack.peek()]>=arr[i]) stack.pop();
            if(stack.isEmpty()) ans[i] = -1;
            else ans[i] = arr[stack.peek()];
            stack.push(i);
        }
        // Your code goes here
        return ans;
    }
}
