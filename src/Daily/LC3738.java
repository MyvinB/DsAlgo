package Daily;

import java.util.Arrays;

public class LC3738 {

    public static void main(String[] args) {
        int[] t = new int[]{1,4,-2,7,9};
        int[] p = new int[]{1,2,3,1,2};
        int[] r = new int[]{8,-8};
        int[] s = new int[]{4};
        int[] f = new int[]{2,2,2,2,2};
        System.out.println(longestSubarray(r));
    }

    public static int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n+1];
        int[] right = new int[n+1];
        int max = 1;
        Arrays.fill(left,1);
        for(int i=1;i<nums.length;i++){
            if(nums[i]>=nums[i-1]){
                //left[i] = left[i-1]+1
                left[i+1] = left[i]+1;

            }
        }
        Arrays.fill(right,1);
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                //right[i] = right[i+1]+1
                right[i+1] = right[i+2]+1;
            }
        }
        for(int i=1;i<=nums.length-1;i++){
            int prev = Integer.MAX_VALUE;
            int next = nums[i];
            if(i>=2){
                prev = nums[i-2];
            }
            max = Math.max(max,left[i]+1);
            max = Math.max(max,right[i]+1);
            if(prev<=next){
                max = Math.max(max,1+left[i-1]+right[i+1]);
            }
        }

        return Math.min(max,n);
    }
}
