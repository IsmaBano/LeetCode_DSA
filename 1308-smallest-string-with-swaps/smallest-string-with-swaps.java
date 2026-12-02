class Solution {
    public void dfs(int curr,int [] visited,int group,List<Integer> graph[]){
        if(visited[curr]!=0){
            return;
        }
        visited[curr]=group;
        for(int des:graph[curr]){
            dfs(des,visited,group,graph);
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        List<Integer>graph[]=new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }
        for(List<Integer> p:pairs){
            int u=p.get(0);
            int v=p.get(1);
            graph[v].add(u);
            graph[u].add(v);
        }
        int group=1;
        int visited[]=new int[n];
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                dfs(i,visited,group,graph);
                group++;
            }
        }
        TreeMap<Integer,Integer> val[]=new TreeMap[group];
        for(int i=0;i<group;i++){
            val[i]=new TreeMap<>();
        }
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            val[visited[i]].put(ch-'a',val[visited[i]].getOrDefault(ch-'a',0)+1);
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            int k=val[visited[i]].firstKey();
            char v=(char)(k+'a');
            if(val[visited[i]].get(k)==1){
                val[visited[i]].remove(k);
            }else{
                val[visited[i]].put(k,val[visited[i]].get(k)-1);
            }
            ans.append(v);
        }
        return ans.toString();
    }
}