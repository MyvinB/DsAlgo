package Topics.Arrays;

public class LC907 {

    public static void main(String[] args) {
        int[] t = new int[]{11,81,94,43,3};
        System.out.println(sumSubarrayMins(t));
    }

    public static int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        int sum = 0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                min = Math.min(arr[j],min);
                sum+=min;
            }
            min = Integer.MAX_VALUE;
        }
        return sum;
    }
}
