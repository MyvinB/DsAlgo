package Striver180;

public class LC152 {

    public static void main(String[] args) {
        int[] t = new int[]{-2};
        System.out.println(maxProduct(t));
    }

    public static int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;
        int n = nums.length;
        for(int i=0;i<nums.length;i++){
            prefix *= nums[i];
            suffix *= nums[n-1-i];
            max = Math.max(max,prefix);
            max = Math.max(max,suffix);
            if(prefix==0) prefix=1;
            if(suffix==0) suffix=1;
        }
        return max;
    }

}

