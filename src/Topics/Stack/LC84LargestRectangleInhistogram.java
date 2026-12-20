package Topics.Stack;

import java.util.Stack;

public class LC84LargestRectangleInhistogram {

    public static void main(String[] args) {
        int[] t = new int[]{2,1,5,6,2,3};
        System.out.println(largestRectangleArea(t));
    }

    /// prevSoln  recoding for practis
    public static int largestRectangleArea(int[] arr) {
        int n = arr.length;
        Stack<Integer> stack = new Stack<>();
        int max = 0;
        for(int i=0;i<=n;i++){
            while(!stack.isEmpty() && (i==n||arr[stack.peek()]>arr[i])){
                int height = arr[stack.pop()];
                int nextSmallestEle = i;
                int prevSmallEle = stack.isEmpty()?-1:stack.peek();
                int width = nextSmallestEle-prevSmallEle-1;
                max= Math.max(max,(height*width));
            }
            stack.push(i);
        }
        return max;
    }
}
