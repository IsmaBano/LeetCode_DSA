class Solution {
    public int longestArithmetic(int[] nums) {
         int n=nums.length;
        int dif[]=new int[n];
        dif[0]=Integer.MIN_VALUE;
        for(int i=1;i<n;i++){
            dif[i]=nums[i]-nums[i-1];
        }
        int pref[]=new int[n];
        int suff[]=new int[n+1];

        for(int i=1;i<n;i++){
            if(dif[i]==dif[i-1]){
                pref[i]=pref[i-1]+1;
            }else{
                pref[i]=1;
            }
        }
        pref[0]=1;
        suff[n-1]=1;
        for(int i=n-2;i>=1;i--){
            if(dif[i]==dif[i+1]){
                suff[i]=suff[i+1]+1;
            }else{
                suff[i]=1;
            }
        }
        int max=3;
        for(int i=0;i<n;i++){
            //lets change i val then

            //changing to make equal to previous
            if(i-1>=0){
                int cnt=pref[i-1]+2;
                max=Math.max(max,cnt);
            }
            // changing to make equal to next
            if(i+1<n){
                int cnt=suff[i+2]+2;
                 max=Math.max(max,cnt);
            }



            //changing to make equal both but if nums[i+1]=nums[i-1]+2*d and d=nums[i-1]-nums[i-2] dif[i] and d=nums[i+2]-nums[i+1]
            if(i+1<n && i-1>=0 ){
               int p=nums[i+1]-nums[i-1];
               if(Math.abs(p)%2==1){
                continue;
               }
               
               int d=Math.abs(p)/2;
               if(p<0){
                d=d*-1;
               }
               int cnt=0;
               if(dif[i-1]==d){
                cnt+=(pref[i-1]+1);
               }else if(i-1>=0){
                cnt++;
               }
               if(i+2<n && dif[i+2]==d){
                cnt+=(suff[i+2]+1);
               }else if(i+1<n){
                cnt++;
               }
               cnt+=1;
               max=Math.max(max,cnt);
               }
            }
        return max;

    }
}