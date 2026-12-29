package Topics.BinarySearch;

public class LC540SingleElementInASortedArray {


    public static void main(String[] args) {
        int[] t = new int[]{1,1,2,3,3,4,4,8,8};
        int[] p = new int[]{1, 1, 2, 2, 3};
        System.out.println(singleNonDuplicate(t));

    }

    public static int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int l = 0 ,h = n-1;
        while(l<h){
            int mid = l+(h-l)/2;
            if(mid%2==0){
                if(nums[mid]==nums[mid+1]){
                    l = mid+1;
                }else{
                    h = mid;
                }
            }else{
                if(nums[mid]==nums[mid-1]){
                    l=mid+1;
                }else{
                    h=mid;
                }
            }
        }
        return nums[l];
    }
}
