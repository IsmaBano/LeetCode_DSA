class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n>m){
            return false;
        }
        int suff[]=new int[m];
        int j=n-1;
        for(int i=m-1;i>=0;i--){
            if(j>=0 && s.charAt(j)==t.charAt(i)){
                j--;
            }
            suff[i]=j+1;
        }
        if(j<0){
            return true;
        }
        if(j==0 && m>2 && suff[1]==1){
            return true;
        }
        int k=0;
        int last=-1;
        for(int i=0;i<m;i++){
            if(s.charAt(k)==t.charAt(i)){
                k++;
                last=i;
                if(i<m-1 && suff[i+1]<=k){
                return true;
            }
            }else{
                 if(i<m-1 && suff[i+1]<=k+1){
                return true;
                 }
            }
            
        }
        if(k==n ||(k==n-1 && last!=m-1)){
            return true;
        }
        return false;
    }
}