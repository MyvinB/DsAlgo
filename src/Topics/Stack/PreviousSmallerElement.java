package Topics.Stack;

import java.util.Arrays;
import java.util.Stack;

public class PreviousSmallerElement {


    public static void main(String[] args) {
        int[] t = new int[]{4,5,2,10,8};
        System.out.println(Arrays.toString(previousSmallerElements(t)));
    }
    public static int[] previousSmallerElements(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            while(!stack.isEmpty() && arr[stack.peek()]>=arr[i]) stack.pop();
            if(stack.isEmpty()) ans[i] = -1;
            else ans[i] = arr[stack.peek()];
            stack.push(i);
        }
        return ans;
    }

}
