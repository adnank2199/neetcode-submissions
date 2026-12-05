class Solution {
    int[][] cache ;
    public int longestCommonSubsequence(String text1, String text2) {
        cache=new int[text1.length()][text2.length()];
        return helper(text1,text2,0,0);
    }

    public int helper(String a, String b, int i, int j) { 
        if(i==a.length() || j==b.length())
        return 0;

        if(cache[i][j]!=0)
        return cache[i][j];

        if(a.charAt(i) == b.charAt(j)) 
        return cache[i][j] = 1 + helper(a,b,i+1,j+1);

        else 
        return cache[i][j] = Math.max(helper(a,b,i+1,j) , helper(a,b,i,j+1));
        
    }
}
