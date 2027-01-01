package Topics.BinarySearch;

import javax.swing.text.StyleContext;

public class MatrixMedian {

    public static void main(String[] args) {
        int[][] t = new int[][]{{1,4,9},
                {2,5,6},
                {3,7,8}
        };//5
        int[][] t1 = new int[][]{{12,30,45},
                {15,33,60},
                {20,38,72}
        };//33
        System.out.println(findMedian(t1));
    }

    public static int findMedian(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int l=Integer.MAX_VALUE, h =Integer.MIN_VALUE;
        int need = (m*n)/2+1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                l=Math.min(matrix[i][j],l);
                h=Math.max(matrix[i][j],h);
            }
        }
        while(l<h){
            int mid = l+(h-l)/2;
            int totalCount = 0;
            for(int[] mat: matrix){
                int count =0;
                for(int i=0;i<n;i++){
                    if(mat[i]<=mid){
                        count++;
                    }
                }
                totalCount+=count;
            }
            if(totalCount<need){
                l=mid+1;
            }else{
                h=mid;
            }
        }
        return l;
    }

}
