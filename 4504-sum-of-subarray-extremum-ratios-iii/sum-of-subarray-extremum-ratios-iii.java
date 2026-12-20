class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans=0;
        int n=nums.length;
        int c=1;
        // for(int i=0;i<n;i++){
        //     long max=0;
        //     long min=Integer.MAX_VALUE;
        //     for(int j=i;j<n;j++){
                
        //             min=Math.min(min,nums[j]);
        //             max=Math.max(max,nums[j]);
        //             ans+=min/max;
        //     }
                

        // }
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                c++;
            }else{
                ans+=(long)c*(c+1)/2;
                c=1;
            }
        }
        ans+=(long)c*(c+1)/2;
        return ans;
    }
}