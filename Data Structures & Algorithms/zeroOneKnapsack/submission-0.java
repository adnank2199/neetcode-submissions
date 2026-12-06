class Solution {
    List<Integer> p ; 
    List<Integer> w ;
    int[][] cache;
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        p = profit ;
        w = weight ;
        cache = new int[p.size()][capacity+1];
        return helper(0,capacity);
    }
    public int helper(int i , int capacity) {
        if(i==p.size() || capacity < 0) 
        return 0;
        if(cache[i][capacity]!=0);
        else
        cache[i][capacity] = (capacity-w.get(i) >=0) ? Math.max(helper(i+1,capacity-w.get(i))+p.get(i),helper(i+1,capacity)) : helper(i+1,capacity);
        return cache[i][capacity];

    }
}
