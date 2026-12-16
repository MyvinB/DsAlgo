package Daily;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC1992 {

    public static void main(String[] args) {
        int[][] land = new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};
        System.out.println(Arrays.deepToString(findFarmland(land)));
    }


    public static int[][] findFarmland(int[][] land) {
        List<int[]> ans  = new ArrayList<>();
        for(int i= 0;i<land.length;i++){
            for(int j=0;j<land[i].length;j++){
                int[] arr = new int[4];
                if(land[i][j]==1){
                    arr[0] = i;
                    arr[1] = j;
                    int[] temp = new int[]{i,j};
                    dfs(land,i,j,temp);
                    arr[2] = temp[0];
                    arr[3] = temp[1];
                    ans.add(arr);
                }
            }
        }
        int[][] res = new int[ans.size()][4];
        for(int i=0;i<ans.size();i++){
            res[i] = ans.get(i);
        }
        return res;
    }


    public static void dfs(int[][] land, int i, int j, int[] max){
        //boundaries
        if(i==land.length || j==land[i].length || land[i][j]==2 || land[i][j]==0){
            return;
        }

        if(land[i][j]==1){
            max[0] = Integer.max(max[0],i);
            max[1] = Integer.max(max[1],j);
            land[i][j] = 2;
        }
        //right
        dfs(land, i,j+1, max);
        //down
        dfs(land,i+1,j, max);
    }
}
