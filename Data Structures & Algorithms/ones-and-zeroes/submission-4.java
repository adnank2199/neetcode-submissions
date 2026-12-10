class Solution {
    int[][][] cache;
    Map<String,int[]> freq ;
    public int findMaxForm(String[] strs, int m, int n) {
        freq = new HashMap<>();
        cache = new int[strs.length+1][m+1][n+1];

        for(String s : strs) {
            int i =0 ;
            int j =0 ;
            for(int k =0;k<s.length();k++) {
                if(s.charAt(k)=='0')
                i++;
                else
                j++;
            }
            freq.put(s,new int[] {i,j});
        }    

        int[][] prev = new int[m+1][n+1];

        for(int i=strs.length-1 ; i>=0;i--) {
            int[][] curr = new int[m+1][n+1];
            for(int f0=0 ; f0<m+1;f0++) {
                for(int f1=0;f1<n+1;f1++) {
                    int skip = prev[f0][f1];

                    int take = (f0+freq.get(strs[i])[0]>=m+1 || f1
                    +freq.get(strs[i])[1]>=n+1) ? 0 :1 + prev[f0+freq.get(strs[i])[0]][f1+freq.get(strs[i])[1]];

                    curr[f0][f1] = Math.max(skip,take);
                }
            }
            prev = curr ;
        } 
        return prev[0][0];
    }
}