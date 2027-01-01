package Topics.BinarySearch;

import java.util.Arrays;

public class AggressiveCows {

    public static void main(String[] args) {
        int[] t = new int[]{0, 3, 4, 7, 10, 9};
        int t1 = 4;
        int[] p = new int[]{4, 2, 1, 3, 6};
        int p1 = 2;

        int[] f = new int[]{10,12,14};
        int f1 = 3;
        System.out.println(aggressiveCows(f,f1));
    }


    public static int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int l =  0, h = nums[n-1]-nums[0];
        while(l<h){
            int mid = l +(h-l+1)/2;
            //calculate min distance possibility
            int cows = 1;
            int prev = nums[0];
            for(int i=1;i<n;i++){
                if(nums[i]>=prev+mid){
                    prev = nums[i];
                    cows++;
                }
            }
            if(cows>=k){
                l=mid;
            }else{
                h=mid-1;
            }
        }
        return l;
    }



}
