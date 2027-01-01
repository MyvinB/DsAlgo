package Topics.BinarySearch;

public class LC410SplitArrayLargestSum {


    public static void main(String[] args) {
        int[] t = new int[]{7,2,5,10,8};
        int m = 2;
        int[] t1 = new int[]{25, 46, 28, 49, 24};
        int t1t=4;
        System.out.println(splitArray(t1,t1t));
    }

    public static int splitArray(int[] nums, int k) {
        int n = nums.length;
        if (k > n) return -1;
        int l = 0, h=0;
        for(int i=0;i<n;i++){
            if(nums[i]>l){
                l = nums[i];
            }
            h+=nums[i];
        }
        while(l<h){
            int mid = l+(h-l)/2;
            int students = 1;
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if (sum + nums[i] > mid) {
                    students++;
                    sum = nums[i];   // new student starts with this number, not 0
                } else {
                    sum += nums[i];
                }
            }
            if(students<=k){
                h=mid;
            }else{
                l=mid+1;
            }

        }
        return l;
    }
}
