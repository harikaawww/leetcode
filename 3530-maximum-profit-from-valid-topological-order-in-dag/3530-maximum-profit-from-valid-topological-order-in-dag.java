class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // already a valid order, so for every node `i` we need all that we can process before it 
        // n = 22 -> recursion/mask/ or something... small 
        int need[] = new int[n]; // what nodes a node `v` needs before we can use it
        for(int ed[]: edges) {
            need[ed[1]] |= (1 << ed[0]); // set bit `ed[0]` at ed[1] pos -> this is req
        }
        int end = 1 << n; 
        int dp[] = new int[end]; 
        Arrays.fill(dp, -1); 
        dp[0] = 0; 
        // so among a subset -> we try to add the next node 
        for(int mask = 0; mask < end; mask++) {
            if(dp[mask] < 0) continue; 
            int pos = Integer.bitCount(mask) + 1; 
            for(int v = 0; v < n; v++) { // next node
                if(((mask >> v) & 1) > 0) continue; // v already accounted for
                if( (mask & need[v]) != need[v]) continue; // all pre-requisite not free

                int next = mask | (1 << v); 
                dp[next] = Math.max(dp[next], dp[mask] + pos * score[v]); 
            }
        }
        return dp[end-1]; 
    }
}