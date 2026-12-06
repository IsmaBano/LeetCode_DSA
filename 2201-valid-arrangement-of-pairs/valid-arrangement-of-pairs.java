class Solution {
    List<Integer> eulerpath;
    public void dfs(int curr,HashMap<Integer,ArrayList<Integer>> map){
        while(map.containsKey(curr) && !map.get(curr).isEmpty()){
            int val=map.get(curr).remove(map.get(curr).size()-1);
            dfs(val,map);
        }
        eulerpath.add(curr);
    }
    public int[][] validArrangement(int[][] pairs) {
        eulerpath=new ArrayList<>();
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        HashMap<Integer,Integer> indeg=new HashMap<>();
        HashMap<Integer,Integer> outdeg=new HashMap<>();
        for(int i=0;i<pairs.length;i++){
            map.computeIfAbsent(pairs[i][0],k->new ArrayList<>());
            map.get(pairs[i][0]).add(pairs[i][1]);
            indeg.put(pairs[i][1],indeg.getOrDefault(pairs[i][1],0)+1);
            outdeg.put(pairs[i][0],outdeg.getOrDefault(pairs[i][0],0)+1);
        }

        //for euler src=outdeg-indeg===1
        int startnode=pairs[0][0];
        for(int node:outdeg.keySet()){
           if (outdeg.getOrDefault(node, 0) - indeg.getOrDefault(node, 0) == 1) {
                startnode = node;  // Node with outdegree > indegree by 1
                break;
           }
        }
        dfs(startnode,map);
          Collections.reverse(eulerpath);
          int ans[][]=new int[eulerpath.size()-1][2];
          for(int i=0;i<eulerpath.size()-1;i++){
           ans[i][0]=eulerpath.get(i);
           ans[i][1]=eulerpath.get(i+1);
          }
          return ans;
    }
}