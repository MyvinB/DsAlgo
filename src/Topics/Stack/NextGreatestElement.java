package Topics.Stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreatestElement {

    public static void main(String[] args) {
        int[] t = new int[]{6,8,0,1,3};
        System.out.println(Arrays.toString(nextLargerElement(t)));
    }

    public static int[] nextLargerElement(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            while(!stack.isEmpty() && arr[stack.peek()]<=arr[i]) stack.pop();
            if(stack.isEmpty()) ans[i] = -1;
            else ans[i] = arr[stack.peek()];
            stack.push(i);
        }
        return ans;
    }


}
