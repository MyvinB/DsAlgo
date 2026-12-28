package Topics.BinarySearch;

public class LC81SearchInRotatedSortedArrayII {

    public static void main(String[] args) {
        int[] nums = new int[]{1,2};
        System.out.println(search(nums,2));
    }


    public static boolean search(int[] nums, int target) {
        int l = 0, h = nums.length-1;
        while(l<h){
            int mid = l+(h-l)/2;
            if (nums[mid] == nums[h]) {
                h--;                                      // can't tell, drop one copy
            }
            else if(nums[mid]>nums[h]){
                //let side is sorted and target present in left
                if(nums[l]<=target && target<=nums[mid]){
                    h=mid;
                }
                //target present in right
                else{
                    l=mid+1;
                }
            }else{
                //right side is sorted
                if(nums[mid]<target && target<=nums[h]){
                    l=mid+1;
                }else{
                    h=mid;
                }
            }
        }
        return nums[l]==target;
    }
}
