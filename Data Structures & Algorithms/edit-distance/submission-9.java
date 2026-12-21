class Solution { 
    int[][] dp ;
    public int minDistance(String w1, String w2) {
        int[] prev = new int[w2.length()+1];
        for(int j=0;j<=w2.length();j++) 
        prev[j] = w2.length() - j;

        for(int i =w1.length()-1 ; i>=0 ; i--) {
            int[] curr = new int[w2.length()+1];
            curr[w2.length()] = w1.length()-i;
            for(int j=w2.length()-1 ; j>=0;j--) {
                if(w1.charAt(i) == w2.charAt(j))
                curr[j] = prev[j+1];
                else {
                    int insert = 1 + curr[j+1];
                    int delete = 1 + prev[j];
                    int replace = 1 + prev[j+1];

                    curr[j] = Math.min(insert,Math.min(delete,replace));
                }
            }
            prev=curr;
        }
        return prev[0];
    }
}
