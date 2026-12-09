class Solution {
    Map<String,int[]> freq;
    int[][][] cache;
    int freq0 ;
    int freq1 ;
    public int findMaxForm(String[] strs, int m, int n) {
        freq = new HashMap<>();
        freq0 = m ;
        freq1 = n ;
        cache = new int[strs.length][m+1][n+1];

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
        return helper(strs,0,0,0);
    }

    public int helper(String[] strs , int i , int f0 , int f1 ) {
        if(i==strs.length)
        return 0;
        
        if(cache[i][f0][f1]!=-1);

        else {
            String s = strs[i];

            int take = ((f0+freq.get(s)[0] <= freq0) && (f1+freq.get(s)[1] <= freq1)) ? helper(strs,i+1,f0+freq.get(s)[0],f1+freq.get(s)[1])+1 : 0 ;
            int skip = helper(strs,i+1,f0,f1);

            cache[i][f0][f1] = Math.max(take,skip);
        }
        return cache[i][f0][f1];
    }
    
}