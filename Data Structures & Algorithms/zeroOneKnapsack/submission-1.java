class Solution {
    List<Integer> p ; 
    List<Integer> w ;
    int[][] cache;
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        int[] prev = new int[capacity+1];

        int row = 0;

        while(row<profit.size()) {
            int col = 0;
            int[] curr = new int[capacity+1];
            while(col<capacity+1) {
                //skip 
                int skip = prev[col];
                //take 
                int take = (col-weight.get(row) < 0) ? 0 : prev[col-weight.get(row)] + profit.get(row);
                curr[col] = Math.max(skip,take);
                col++;
            }
            prev=curr;
            row++;
        }

        return prev[capacity];
    }
}
