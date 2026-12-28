package Topics.Hashing;

import java.util.HashMap;
import java.util.HashSet;

public class LC128LongestConsecutiveSequence {

    public static void main(String[] args) {
        int[] t = new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println(longestConsecutive(t));
    }

    public static int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;
        int maxCount = 0;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int x:set){
            if(!set.contains(x-1)){
                //starting point
                int m = x+1;
                while(set.contains(m)){
                    m++;
                }
                maxCount = Math.max(maxCount,m-x);
            }
        }
        return maxCount;
    }
}
