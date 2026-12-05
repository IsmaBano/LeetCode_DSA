class Solution {
    public String resultingString(String s) {
        Stack<Character > st=new Stack<>();
        for(char ch:s.toCharArray()){
           if(!st.isEmpty() && (Math.abs(st.peek()-ch)==1 || (ch=='a' && st.peek()=='z') || (ch=='z' && st.peek()=='a'))){
              st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
         ans=ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}