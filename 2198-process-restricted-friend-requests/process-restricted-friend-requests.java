class Solution {
    int par[];
    int rank[];
    HashSet<Integer> enemy[];
    public int find(int x){
        if(par[x]==x){
            return x;
        }
        return par[x]=find(par[x]);
    }
    public void add(int x,int y){
        int parx=find(x);
        int pary=find(y);
        if(parx==pary){
            return;
        }
        if(rank[parx]>rank[pary]){
             par[pary]=parx;
             //all pary enemy is now all parx eney too
             for(Integer k:enemy[pary]){
                enemy[parx].add(k);
             }
        }else if(rank[parx]<rank[pary]){
         par[parx]=pary;
         for(Integer k:enemy[parx]){
                enemy[pary].add(k);
             }
        }else{
        par[parx]=pary;
        rank[pary]++;
        for(Integer k:enemy[parx]){
                enemy[pary].add(k);
             }
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        par=new int[n];
        rank=new int[n];
        enemy=new HashSet[n];
        for(int i=0;i<n;i++){
            par[i]=i;
            rank[i]=1;
            enemy[i]=new HashSet<>();
        }
        for(int i=0;i<restrictions.length;i++){
            int x=restrictions[i][0];
            int y=restrictions[i][1];
            enemy[x].add(y);
            enemy[y].add(x);
        }
        boolean ans[]=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int u=requests[i][0];
            int v=requests[i][1];
            int paru=find(u);
            int parv=find(v);
            boolean flag=true;
            for(Integer k:enemy[paru]){
                int p=find(k);
                if(p==parv){
                    flag=false;
                    break;
                }
            }
             for(Integer k:enemy[parv]){
                int p=find(k);
                if(p==paru){
                    flag=false;
                    break;
                }
            }
            ans[i]=flag;
            if(flag){
                add(u,v);
            }
        }
        return ans;
    }
}