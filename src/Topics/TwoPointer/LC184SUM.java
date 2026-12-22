package Topics.TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC184SUM {

    public static void main(String[] args) {
        int[] t = new int[]{1,0,-1,0,-2,2};
        int[] t1 = new int[]{2,2,2,2,2};
        System.out.println(fourSum(t1,8));
    }


    public static List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n;j++){
                if(j!=i+1 && nums[j]==nums[j-1]) continue;
                int l= j+1;
                int h = n-1;
                while(l<h){
                    long sum = nums[i]+nums[j]+nums[l]+nums[h];
                    if(target==sum){
                        List<Integer> temp = new ArrayList<>();
                        temp.add(nums[i]);temp.add(nums[j]);temp.add(nums[l]);temp.add(nums[h]);
                        res.add(temp);
                        while(l+1<n && nums[l]==nums[l+1])l++;
                        while(h-1>0 && nums[h]==nums[h-1])h--;
                        l++;h--;
                    }
                    else if(sum>target){
                        h--;
                    }else{
                        l++;
                    }
                }
            }
        }
        return res;
    }
}
