class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        return Math.max(bound(need1, cost1, need2, cost2, costBoth), bound(need2, cost2, need1, cost1, costBoth));
        }
         private long bound(long need1, int cost1, long need2, int cost2, int costBoth) {
        int pA = Math.min(cost1,costBoth);
        int pB = Math.min(cost2, costBoth - pA); 
        return need1* pA +need2 *pB;
         }
    
}