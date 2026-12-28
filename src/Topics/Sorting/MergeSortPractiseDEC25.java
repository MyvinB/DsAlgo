package Topics.Sorting;

import java.util.Arrays;

public class MergeSortPractiseDEC25 {


    public static void main(String[] args) {
        int[] t = new int[]{7, 4, 1, 5, 3};
        System.out.println(Arrays.toString(mergeSort(t)));
    }


    public static int[] mergeSort(int[] nums) {
        mergeSortDivider(nums,0,nums.length-1);
        return nums;
    }


    public static void mergeSortDivider(int[] nums, int low,int high){
        if(low>=high) return;
        int mid = low+(high-low)/2;
        mergeSortDivider(nums,low,mid);
        mergeSortDivider(nums,mid+1,high);
        mergeIt(low,mid,high,nums);
    }


    public static void mergeIt(int low, int mid, int high, int[] nums){
        int[] temp = new int[high-low+1];
        int k = 0;
        int left = low;
        int right = mid+1;
        while(left<=mid && right<=high){
            if(nums[left]<=nums[right]){
                temp[k++] = nums[left++];
            }else if(nums[right]<nums[left]){
                temp[k++] = nums[right++];
            }
        }

        while(left<=mid){
            temp[k++] = nums[left++];
        }

        while(right<=high){
            temp[k++] = nums[right++];
        }

        for(int p=low;p<=high;p++){
            nums[p] = temp[p-low];
        }
    }

}
