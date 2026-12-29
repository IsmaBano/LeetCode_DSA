class Solution {
    int n;
    int dp[];
    public int solve(int mask,int cnt,int[] score,List<Integer> graph[],int indeg[]){
         int ans=0;
        if(mask==((1<<n)-1)){
            return ans;
        }
        if(dp[mask]!=-1){
            return dp[mask];
        }
        for(int j=0;j<n;j++){
            int reqmask=indeg[j];
            if((reqmask&mask)==reqmask && (((1<<j)&mask)==0)){
                int val=score[j]*cnt+solve(mask|(1<<j),cnt+1,score,graph,indeg);
                 ans=Math.max(ans,val);
            }
        }
        return dp[mask]= ans;
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n=n;
        dp=new int[1<<n];
        Arrays.fill(dp,-1);
        List<Integer> graph[]=new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
            
        }
        int indeg[]=new int[n];
        for(int ed[]:edges){
            int u=ed[0];
            int v=ed[1];
            graph[u].add(v);
            indeg[v]=indeg[v]|(1<<u);
        }
        //lets reverse
        int max=0;
        for(int i=0;i<n;i++){
            if(indeg[i]==0){
               int ans=score[i]+solve(1<<i,2,score,graph,indeg);
               max=Math.max(max,ans);
            }
        }
       return max;
    }
}