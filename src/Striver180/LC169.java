package Striver180;

public class LC169 {

    public static void main(String[] args) {
        int[] t = new int[]{2,2,1,1,1,2,2};
        System.out.println(majorityElement(t));
    }


    public static int majorityElement(int[] nums) {
        int n = nums.length;
        int count = 0;
        int majority = 0;
        for (int i = 0; i < n; i++) {
            if(nums[i]==nums[majority]){
                count++;
            }else{
                count--;
            }
            if(count==0){
                majority = i;
                count = 1;
            }
        }
        return nums[majority];
    }
}
