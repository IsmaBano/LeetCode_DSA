class Solution {
    public boolean check(String s,String sub,HashMap<Character,HashSet<Character>> map){
        for(int i=0;i<sub.length();i++){
            if(sub.charAt(i)==s.charAt(i)){
                continue;
            }
            if(map.containsKey(sub.charAt(i)) &&map.get(sub.charAt(i)).contains(s.charAt(i))){

            }else{
                return false;
            }
        }
        return true;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n=s.length();
        int m=sub.length();
        HashMap<Character,HashSet<Character>> map=new HashMap<>();
        for(char[] ch:mappings){
            char old=ch[0];
            char ne=ch[1];
            if(!map.containsKey(old)){
                map.put(old,new HashSet<>());
            }
            map.get(old).add(ne);
        }
        for(int i=m;i<=n;i++){
          String str=s.substring(i-m,i);
          if(check(str,sub,map)){
            return true;
          }
        }
        return false;
    }
}