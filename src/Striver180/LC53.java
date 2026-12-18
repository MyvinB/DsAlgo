package Striver180;

public class LC53 {
    public static void main(String[] args) {
        int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums));
    }

    public static int maxSubArray(int[] nums) {
        int prefixSum = 0;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            prefixSum += nums[i];
            max = Math.max(max,prefixSum);
            if(prefixSum<0) prefixSum = 0;
        }
        return max;
    }
}
