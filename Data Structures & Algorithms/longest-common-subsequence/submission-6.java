
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {

        int[] prev = new int[text2.length()];

        for (int i = text1.length() - 1; i >= 0; i--) {

            int[] curr = new int[text2.length()];

            for (int j = text2.length() - 1; j >= 0; j--) {

                if (text1.charAt(i) == text2.charAt(j)) {
                    curr[j] = (j + 1 > text2.length() - 1)
                        ? 1
                        : 1 + prev[j + 1];
                } else {
                    curr[j] = (j + 1 > text2.length() - 1)
                        ? prev[j]
                        : Math.max(curr[j + 1], prev[j]);
                }
            }

            prev = curr;
        }

        return prev[0];
    }
}
