package Topics.Hashing;

import java.util.HashMap;

public class LongestSubarrayWithSumK {

    public static void main(String[] args) {
        int[] t = new int[]{10, 5, 2, 7, 1, 9};
        System.out.println(longestSubarray(t,15));
    }

    public static int longestSubarray(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int preSum = 0;
        int max = 0;
        for(int i=0;i<nums.length;i++){
            preSum += nums[i];
            if(map.containsKey(preSum-k)){
                max = Math.max(max,i-map.get(preSum-k));
            }
            map.putIfAbsent(preSum,i);
        }
        return max;
    }
}
