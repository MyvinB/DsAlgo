package Topics.TwoPointer;

public class LC42TrappingRainWater {

    public static void main(String[] args) {
        int[] t = new int[]{0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(t));
    }

    public static int trap(int[] arr) {
        int n = arr.length;
        int leftMax = 0, rightMax = 0, l = 0, r = n-1;
        int total = 0;
        while(l<r){
            if(arr[l]<=arr[r]){
                if(leftMax>arr[l]){
                    total += leftMax - arr[l];
                } else leftMax = arr[l];
                l++;
            }
            else{
                if(arr[r]<rightMax){
                    total+= rightMax - arr[r];
                } else{
                    rightMax = arr[r];
                }
                r--;
            }
        }
        return total;
    }
}
