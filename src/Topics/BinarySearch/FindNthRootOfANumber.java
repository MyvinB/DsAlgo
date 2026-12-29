package Topics.BinarySearch;

public class FindNthRootOfANumber {

    public static void main(String[] args) {

    }

    public int NthRoot(int N, int M) {
        int l = 0, h=M;
        while(l<=h){
            int mid = l+(h-l)/2;
            int cmp = compare(mid,N,M);
            if(cmp==0) return mid;
            if(cmp<0){
                l=mid+1;
            }else h=mid-1;
        }
        return -1;
    }

    public int compare(int mid, int n, int m){
        long result = 1;
        for(int i=0;i<n;i++){
            result*=mid;
            if(result>m) return 1;
        }
        return result==m?0:-1;
    }
}
