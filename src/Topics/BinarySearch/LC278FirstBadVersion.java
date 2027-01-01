package Topics.BinarySearch;

public class LC278FirstBadVersion {

    public static void main(String[] args) {

    }

    boolean isBadVersion(int n){
        return false;
    }

    public int firstBadVersion(int n) {
        int l = 1;
        int h = n;
        while(l<h){
            int mid = l+(h-l)/2;
            if(!isBadVersion(mid)){
                l=mid+1;
            }else{
                h=mid;
            }
        }
        return l;
    }

}
