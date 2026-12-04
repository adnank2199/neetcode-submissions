class Solution {
    int R ; 
    int C ;
    public int uniquePathsWithObstacles(int[][] g) {
        R=g.length;
        C=g[0].length;
        int[] prev = new int[C];
        Arrays.fill(prev,0);

        int row = R-1 ; 

        while(row>=0) {
            int col = C-1;
            int[] curr = new int[C];
            while(col>=0) {
                if(g[row][col] == 1)
                curr[col]=0;
                else if(col==C-1 && row==R-1)
                curr[col]=1;
                else
                {
                    int right = col+1 == C ? 0 : curr[col+1];
                    int down = prev[col];
                    curr[col]=down+right;
                }
                col--;
            }
            prev = curr;
            row--;
        }
    return prev[0];
    }
}