class Solution {
    Integer dp[][];
    public int solve(int i,int last,String s){
        if(i>=s.length()){
            return 0;
        }
        if(dp[i][last]!=null){
            return dp[i][last];
        }
        char ch=s.charAt(i);
        int ans=Integer.MAX_VALUE;
        if(ch=='H'){
            //left pe rakh chuke h to age wala skip kar sakte ha nhi to aage rakh do
            if(last==1){
              int val1=solve(i+1,0,s);
               ans=Math.min(ans,val1);
               if(i+1<s.length() && s.charAt(i+1)=='.'){
                    int val=solve(i+2,1,s);
                    if(val!=Integer.MAX_VALUE){
                        val++;
                    }
                    ans=Math.min(ans,val);
                }
            }else{
                if(i+1>=s.length()|| s.charAt(i+1)=='H'){
                     //do nothing
                }else{
                    int val=solve(i+2,1,s);
                    if(val!=Integer.MAX_VALUE){
                        val++;
                    }
                    ans=Math.min(ans,val);
                }
            }
        }else{
            //skip or rakho
            int val=solve(i+1,1,s);
            if(val!=Integer.MAX_VALUE){
                        val++;
               }
            int val1=solve(i+1,0,s);
            ans=Math.min(ans,val);
            ans=Math.min(ans,val1);
        }
        return dp[i][last]= ans;
    }
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        dp=new Integer[n][2];
        int res= solve(0,0,hamsters);
        if(res==Integer.MAX_VALUE){
            res=-1;
        }
        return res;
    }
}