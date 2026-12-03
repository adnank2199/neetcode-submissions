class Solution {
    public int uniquePaths(int m, int n) {
        int[] prev = new int[m];
        Arrays.fill(prev,0);

        for(int i =n-1;i>=0;i--) {
            int[] curr = new int[m];
            curr[m-1]=1;
            for(int j=m-2;j>=0;j--) {
                curr[j]=curr[j+1] + prev[j];
            }
            prev = curr; 
        }
        return prev[0];

    }
}
