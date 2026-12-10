class Solution {
    int[][][] cache;
    Map<String,int[]> freq ;
    public int findMaxForm(String[] strs, int m, int n) {
        freq = new HashMap<>();
        cache = new int[strs.length+1][m+1][n+1];

        for(int i=0;i<strs.length;i++){
            for(int j=0;j<m+1;j++){
                Arrays.fill(cache[i][j] , -1);
            }
        }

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

        for(int i=strs.length-1 ; i>=0;i--) {
            for(int f0=0 ; f0<m+1;f0++) {
                for(int f1=0;f1<n+1;f1++) {
                    int skip = cache[i+1][f0][f1];

                    int take = (f0+freq.get(strs[i])[0]>=m+1 || f1
                    +freq.get(strs[i])[1]>=n+1) ? 0 :1 + cache[i+1][f0+freq.get(strs[i])[0]][f1+freq.get(strs[i])[1]];

                    cache[i][f0][f1] = Math.max(skip,take);
                }
            }
        } 
        return cache[0][0][0];
    }
}