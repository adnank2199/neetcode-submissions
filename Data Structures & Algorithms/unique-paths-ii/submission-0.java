class Solution {
    int[][] cache;
    int R ; 
    int C ;
    public int uniquePathsWithObstacles(int[][] g) {
        R=g.length;
        C=g[0].length;
        cache = new int[R][C];
        return dfs(g,0,0);
    }
    
    public int dfs(int[][] g , int row , int col) {
        if(R==row || C==col)
        return 0;
        if(Math.min(row,col) < 0) 
        return 0;
        if(g[row][col] == 1)
        return 0;
        if(row==R-1 && col==C-1)
        return 1;
        if(cache[row][col]!=0);
        else
        cache[row][col]=dfs(g,row+1,col) + dfs(g,row,col+1);

        return cache[row][col];
    }
}