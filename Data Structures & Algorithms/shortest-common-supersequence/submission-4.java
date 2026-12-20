class Solution {
    int[][] dp;

    public String shortestCommonSupersequence(String s1, String s2) {
        dp = new int[s1.length() + 1][s2.length() + 1];

        helper(s1, s2, 0, 0);

        int i = 0, j = 0;
        StringBuilder s = new StringBuilder();

        while (i != s1.length() || j != s2.length()) {
            if(i==s1.length()) {
                s.append(s2.substring(j));
                break;
            }
            if(j==s2.length()) {
                s.append(s1.substring(i));
                break;
            }
            if(s1.charAt(i) == s2.charAt(j)) {
                s.append(s1.charAt(i));
                i+=1;
                j+=1;
            }
            else {
                int b= dp[i][j+1];
                int a = dp[i+1][j];

                if(a < b) {
                    s.append(s1.charAt(i));
                    i+=1;
                }
                else {
                    s.append(s2.charAt(j));
                    j+=1;
                }
            }

        }

        return s.toString();
    }

    public int helper(String s1, String s2, int i, int j) {
        if (i == s1.length())
            return dp[i][j] = s2.length() - j;

        if (j == s2.length())
            return dp[i][j] = s1.length() - i;

        if (dp[i][j] != 0)
            return dp[i][j];

        if (s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = 1 + helper(s1, s2, i + 1, j + 1);
        } else {
            int a = 1 + helper(s1, s2, i + 1, j);
            int b = 1 + helper(s1, s2, i, j + 1);

            return dp[i][j] = Math.min(a, b);
        }
    }
}