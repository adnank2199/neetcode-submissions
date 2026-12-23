class Solution {
    int ROW ; 
    int COL ;
    int[][] dp ;
    public int longestIncreasingPath(int[][] matrix) {
        
        ROW = matrix.length;
        COL = matrix[0].length;
        int max = 0 ;
        dp = new int[ROW][COL]; 
        for(int i =0;i<ROW;i++)
        Arrays.fill(dp[i],-1);
        for(int i =0;i<ROW;i++){
            for(int j =0;j<COL;j++) {
                max = Math.max(max,helper(matrix,i,j));
            }
        }
        return max;
    }

    public int helper(int[][] m , int i , int j) {
        if(i==ROW || j==COL)
        return 0; 

        if(dp[i][j]!=-1)
        return dp[i][j];

        int right = (j!=COL-1) && (m[i][j+1] > m[i][j]) ? helper(m,i,j+1) : 0;
        int left = (j!=0) && (m[i][j-1] > m[i][j]) ? helper(m,i,j-1) : 0;
        int up = (i!=0) && (m[i-1][j] > m[i][j]) ? helper(m,i-1,j) : 0;
        int down = (i!=ROW-1) && (m[i+1][j] > m[i][j]) ? helper(m,i+1,j) : 0;

        return dp[i][j] = 1 + Math.max(Math.max(right,left),Math.max(up,down));
    }
}
