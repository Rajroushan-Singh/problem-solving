class Solution {
    public long minCost(int[] nums) {
        int n=nums.length;
        int cnt=0;
        long ans=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            cnt=i>0 && nums[i]==nums[i-1] ? cnt=cnt+1:1;
            if(cnt>1 || (0<i && i<n-1)){
                ans=Math.min(1L*(n-cnt)*nums[i],ans);
            }
            
        }
        
        return ans;
    }
}