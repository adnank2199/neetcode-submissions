class Solution {
    int total ;
    int[][] cache ;
    public int lastStoneWeightII(int[] stones) {
        total=0;
        for(int i : stones)
        total+=i;
        cache = new int[stones.length+1][total+1];

        for(int i=0;i<total+1;i++) {
            cache[stones.length][i] = Math.abs(total-i-i);
        }
        
        for(int i =stones.length-1;i>=0;i--) {
            for(int j=0;j<total+1;j++) {
                int take = (j+stones[i] > total) ? Integer.MAX_VALUE : cache[i+1][j+stones[i]];
                cache[i][j]=Math.min(take,cache[i+1][j]);
            }
        }

        return cache[0][0];
    }

    public int helper(int[] stones ,int i , int sum) {
        if(i==stones.length)
        return Math.abs((total-sum)-sum);

        if(cache[i][sum]!=-1);
        else 
        {int stone = stones[i];
        cache[i][sum] = Math.min(helper(stones,i+1,sum+stone) , helper(stones,i+1,sum));}
        return cache[i][sum];
    }
}