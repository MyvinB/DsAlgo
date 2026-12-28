package Topics.Hashing;

import java.util.HashMap;

public class LC560SubarraySumEqualsK {

    public static void main(String[] args) {
        int[] t = new int[]{1,-1,1};
        System.out.println(subarraySum(t,1));
    }

    public static int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int n = nums.length;
        int preSum = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {
            preSum+=nums[i];
            if(map.containsKey(preSum-k)){
                count += map.get(preSum-k);
            }
            map.put(preSum,map.getOrDefault(preSum,0)+1);
        }
        return count;
    }
}
