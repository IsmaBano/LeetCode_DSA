class Solution {
    int n;
    //
    long dp[];
    public long solve(int i,int k,long pref[],long prefcost[]){
        if(i>=n){
            return 0;
        }
        int idx=1;
        if(dp[i]!=Long.MAX_VALUE){
            return dp[i];
        }
        long ans=Long.MAX_VALUE;
        for(int start=i;start<n;start++){
          long X=(pref[start+1])*(prefcost[start+1]-prefcost[i]);
          long Y=k*(prefcost[n]-prefcost[i]);
          long curr=X+Y+solve(start+1,k,pref,prefcost);
           ans=Math.min(ans,curr);
        }
        return dp[i]=ans;
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        n=nums.length;
        long pref[]=new long[n+1];
        long prefcost[]=new long[n+1];
        dp=new long[n];
          Arrays.fill(dp,Long.MAX_VALUE);
        for(int i=0;i<n;i++){
            pref[i+1]=pref[i]+nums[i];
            prefcost[i+1]=prefcost[i]+cost[i];
          
        }
        long ans=solve(0,k,pref,prefcost);
        return ans;
    }
}