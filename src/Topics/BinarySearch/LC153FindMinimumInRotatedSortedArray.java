package Topics.BinarySearch;

public class LC153FindMinimumInRotatedSortedArray {

    public static void main(String[] args) {
        int[] t = new int[]{2,3,4,5,1};
        System.out.println(findMin(t));
    }

    public static int findMin(int[] nums) {
        int l = 0, h = nums.length-1;
        while (l<h){
            int mid = l+(h-l)/2;
            if(nums[mid]>nums[h]){
                l=mid+1;
            }
            else h=mid;
        }
        return nums[l];
    }
}
