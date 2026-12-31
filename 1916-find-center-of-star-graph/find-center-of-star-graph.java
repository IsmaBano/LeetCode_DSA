class Solution {
    public int findCenter(int[][] edges) {
      HashMap<Integer,Integer> map=new HashMap<>();
      for(int ed[]:edges){
        int u=ed[0];
        int v=ed[1];
        map.put(u,map.getOrDefault(u,0)+1);
         map.put(v,map.getOrDefault(v,0)+1);
      }
      int max=0;
      int ans=-1;
      for(Integer key:map.keySet()){
        int val=map.get(key);
        if(val>max){
            ans=key;
            max=val;
        }
      }
      return ans;
    }
}