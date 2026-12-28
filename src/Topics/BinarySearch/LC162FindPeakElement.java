package Topics.BinarySearch;

public class LC162FindPeakElement {


    public static void main(String[] args) {
        int[] t = new int[]{1,2,1,3,5,6,4};
        System.out.println(findPeakElement(t));
    }


    public static int findPeakElement(int[] nums) {
        int n = nums.length;
        int l=0, h = n-1;
        while(l<h){
            int mid = l+(h-l)/2;
            if(nums[mid]<nums[mid+1]){
                l=mid+1;
            }else{
                h=mid;
            }
        }
        return l;
    }
}
