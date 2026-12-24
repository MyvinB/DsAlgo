package Topics.TwoPointer;

import java.util.Arrays;

public class LC88MergeSortedArray {

    public static void main(String[] args) {
        int[] t = new int[]{1,4,8,0,0,0};
        int[] t1 = new int[]{2,3,9};
        mergeOptimaBest(t,3,t1,3);
        System.out.println(Arrays.toString(t));
    }

    /*

    Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
        1 2
     */

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] ans = new int[m+n];
        int i=0,j=0,k=0;
        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                ans[k++] = nums1[i];
                i++;
            } else {
                ans[k++] = nums2[j];
                j++;
            }
        }
        while(i<m){
            ans[k++] = nums1[i++];
        }
        while(j<n){
            ans[k++] = nums2[j++];
        }
        for(int p=0;p<m+n;p++){
            nums1[p] = ans[p];
        }
    }


    public static void mergeOptimaBest(int[] nums1, int m, int[] nums2, int n){
        int i = m-1;
        int j = n-1;
        int k = m+n-1;
        while (j>=0 ) {
            if (i>=0 && nums1[i] >= nums2[j]) {
                nums1[k--] = nums1[i];
                i--;
            } else {
                nums1[k--] = nums2[j];
                j--;
            }
        }
    }

    public static void mergeGapMethod(int[] nums1, int m, int[] nums2, int n){
        //Filling the arrays.
        for(int i=0;i<n;i++){
            nums1[i+m] = nums2[i];
        }
        int len = m+n;
        int gap = (len+1)/2; //ceil value +1
        while(gap>0){
            for(int i=0;i+gap<len;i++){
                if(nums1[i]>nums1[i+gap]){
                    int temp = nums1[i];
                    nums1[i] = nums1[i+gap];
                    nums1[i+gap] = temp;
                }
            }
            if(gap==1) break;
            gap = (gap+1)/2; //ceil value +1
        }

    }

    private static void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

