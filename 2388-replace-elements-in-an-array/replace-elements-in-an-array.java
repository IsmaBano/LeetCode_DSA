class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
           if(!map.containsKey(num)){
            map.put(num,new ArrayList<>());
           }
           map.get(num).add(i);
        }
        for(int op[]:operations){
            if(map.containsKey(op[0])){
                //transfer all idex of op[0] to op[1]
                List<Integer>temp=map.get(op[0]);
                if(!map.containsKey(op[1])){
                    map.put(op[1],new ArrayList<>());
                }
                for(int t:temp){
                  map.get(op[1]).add(t);
                }
                map.remove(op[0]);
            }
        }
        for(Integer key: map.keySet()){
            List<Integer> temp=map.get(key);
            for(int t:temp){
                nums[t]=key;
            }
        }
        return nums;
    }
}