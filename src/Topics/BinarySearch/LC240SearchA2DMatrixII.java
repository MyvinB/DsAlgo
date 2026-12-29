package Topics.BinarySearch;

public class LC240SearchA2DMatrixII {

    public static void main(String[] args) {
       int[][] t = new int[][] {{1,4,7,11,15},
                                {2,5,8,12,19},
                                {3,6,9,16,22},
                                {10,13,14,17,24},
                                {18,21,23,26,30}};
        System.out.println(searchMatrix(t,5));

    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int r =0 , c = n-1;

        while(r<m && c>=0){
            if(matrix[r][c]==target) return true;
            if(matrix[r][c]<target){
                r++;
            }else{
                c--;
            }
        }
        return false;
    }
}
