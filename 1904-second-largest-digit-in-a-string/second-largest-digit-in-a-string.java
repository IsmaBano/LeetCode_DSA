class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int smax=-1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int val=ch-'0';
                if(val>max){
                    smax=max;
                    max=val;
                }else if(val>smax && val!=max){
                    smax=val;
                }
            }
        }
        return smax;
    }
}