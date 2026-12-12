class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int a=nums[n-3];
        int b=nums[n-2];
        int c=nums[n-1];
        long ans=a*b*1L*c;
       
            ans=Math.max(ans,1L*b*c*(long)(1e5));
            ans=Math.max(ans,1L*nums[0]*c*(long)(-1e5));
        ans=Math.max(ans,1L*a*b*(long)(1e5));
        ans=Math.max(ans,1L*nums[0]*nums[1]*(long)(1e5));
        ans=Math.max(ans,1L*nums[0]*nums[1]*nums[n-3]);
        return ans;
    }
}