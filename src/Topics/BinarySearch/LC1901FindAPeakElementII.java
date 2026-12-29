package Topics.BinarySearch;

public class LC1901FindAPeakElementII {

    public static void main(String[] args) {
        System.out.println();
    }


    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int l = 0, h = n-1;
        while(l<h){
            int mid = l+(h-l)/2;
            int r = findMaxRow(mat,mid);
            if(mat[r][mid]<mat[r][mid+1]){
                l = mid+1;
            }else{
                h = mid;
            }
        }
        return new int[]{findMaxRow(mat,l),l};
    }

    private int findMaxRow(int[][] mat, int col) {
        int idx = 0;
        for (int i = 1; i < mat.length; i++) {
            if (mat[i][col] > mat[idx][col]) idx = i;
        }
        return idx;
    }
}


