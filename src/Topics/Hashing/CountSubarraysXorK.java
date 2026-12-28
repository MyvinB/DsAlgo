package Topics.Hashing;

import java.util.HashMap;
import java.util.Map;

public class CountSubarraysXorK {

    public int subarraysWithXorK(int[] nums, int k) {
        int n = nums.length;
        int xr = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(xr,1);
        int count = 0;
        for(int i=0;i<nums.length;i++){
            xr = xr^nums[i];
            //x = xr ^ k.   x^k = xr  so x^k^k = xr^k ie x = xr^k;
            int x = xr^k;
            count+=map.getOrDefault(x,0);
            map.put(xr, map.getOrDefault(xr,0)+1);
        }
        return count ;
    }
}
