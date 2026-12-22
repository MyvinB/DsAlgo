package Topics.TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC31NextPermutation {

    public static void main(String[] args) {
        int[] t = new int[]{1,2,3};
        int[] t1 = new int[]{2,1,5,4,3,0,0};
        nextPermutation(t1);
        System.out.println(Arrays.toString(t1));
    }

    public static void nextPermutation(int[] nums) {
        int n = nums.length;
        int idx = -1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                idx=i;
                break;
            }
        }
        if(idx!=-1){
            for(int i=n-1;i>idx;i--){
                if(nums[i]>nums[idx]){
                    swap(i,idx,nums);
                    break;
                }
            }
        }
        int i = idx+1, j=n-1;
        while(i<j){
            swap(i++,j--,nums);
        }
    }

    public static void swap(int i,int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }


    public static void recur(int[] nums, List<Integer> temp, int k,List<List<Integer>> res){
        int n = nums.length;
        if (temp.size() == n) {
            res.add(new ArrayList<>(temp));
            return;
        }
        for (int i = 0; i < n; i++) {
            if (!temp.contains(nums[i])) {
                temp.add(nums[i]);
                recur(nums, temp, k + 1, res);
                temp.remove(temp.size() - 1);
            }
        }
    }
}
