class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int a = text1.length();
        int b = text2.length();
        int[] prev = new int [b];
        

        int row = a-1;

        while(row>=0) {
            int col = b-1;
            int[] curr = new int[b];
            while(col>=0) {
                if(text1.charAt(row)==text2.charAt(col)) {
                    int diag = (col+1==b) ? 0 : prev[col+1];
                    curr[col] = 1 + diag;
                }
                else {
                    int right = (col+1==b) ? 0 : curr[col+1];
                    curr[col] = Math.max(prev[col],right);
                }
                col--;
            }
            prev=curr;
            row--;
        }
        return prev[0];
    }
}
