class Solution {
    public int minDeletions(int[] nums) {
        int n=nums.length;
        int ans=nums[0];
        int k=0;
        for(int i=1;i<n;i++){
            if((ans^nums[i])==0){
                k++;
            }
            ans=nums[i];
            
        }
        return k;
    }
}