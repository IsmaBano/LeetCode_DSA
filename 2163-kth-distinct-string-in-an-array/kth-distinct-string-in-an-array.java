class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String s:arr){
            if(!map.containsKey(s)){
                map.put(s,0);
            }
            map.put(s,map.get(s)+1);
        }
        int cnt=0;
        for(String s:arr){
          if(map.get(s)==1){
            cnt++;
            if(cnt==k){
                return s;
            }
          }
        }
        return "";
    }
}