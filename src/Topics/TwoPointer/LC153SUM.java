package Topics.TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC153SUM {

    public static void main(String[] args) {
        int[] nums = new int[]{-1,0,1,2,-1,-4};
        //-4,-1,-1,0,1,2
        System.out.println(threeSum(nums));
    }


    public static List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int l= i+1;
            int h= n-1;
            while(l<h){
                int sum = nums[i]+nums[l]+nums[h];
                if(sum==0){
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);temp.add(nums[l]);temp.add(nums[h]);res.add(temp);
                    while(l+1<n && nums[l]==nums[l+1])l++;
                    while(h>0 && nums[h]==nums[h-1])h--;
                    l++;h--;
                }
                else if(sum>0){
                    h--;
                }else{
                    l++;
                }
            }
        }
        return res;
    }

}
