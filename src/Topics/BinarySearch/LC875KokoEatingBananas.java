package Topics.BinarySearch;

public class LC875KokoEatingBananas {

    public static void main(String[] args) {
        int[] t = new int[]{3,6,7,11};
        System.out.println(minEatingSpeed(t,8));
    }

    public static int minEatingSpeed(int[] piles, int hour) {
        int max = 0;
        int n = piles.length;
        for(int i=0;i<n;i++){
            if(piles[i]>max){
                max = piles[i];
            }
        }
        int l = 1, h = max;
        while(l<h){
            int mid = l+ (h-l)/2;
            int total = 0;
            for(int i=0;i<n;i++){
                total+=(piles[i]+mid-1)/mid; // Same as Math.ceil((double)piles[i]/mid)
            }
            if(total>hour){
                l = mid+1;
            }else{
                h=mid;
            }
        }
        return l;
    }
}
