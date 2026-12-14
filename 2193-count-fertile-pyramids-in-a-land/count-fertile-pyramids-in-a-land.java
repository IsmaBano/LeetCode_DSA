class Solution {
    public int countPyramids(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int cnt=0;
        int temp[]=new int[n];
        for(int i=m-1;i>=0;i--){
             int curr[]=new int[n];
            for(int j=1;j<n-1;j++){
            //checking pyr
               if(i+1<m && j-1>=0 && j+1<n && grid[i][j]==1 && grid[i+1][j]==1 && grid[i+1][j-1]==1 && grid[i+1][j+1]==1){
                    curr[j]=1+Math.min(temp[j-1],Math.min(temp[j],temp[j+1]));
                    cnt+=curr[j];
                }
                
            }
            temp=curr;
        }
        Arrays.fill(temp,0);
        for(int i=0;i<m;i++){
             int curr[]=new int[n];
            for(int j=1;j<n-1;j++){
            //checking pyr
               if(i-1>=0 && j-1>=0 && j+1<n && grid[i][j]==1 && grid[i-1][j]==1 && grid[i-1][j-1]==1 && grid[i-1][j+1]==1){
                    curr[j]=1+Math.min(temp[j-1],Math.min(temp[j],temp[j+1]));
                    cnt+=curr[j];
                }
                
            }
            temp=curr;
        }
        return cnt;
    }
}