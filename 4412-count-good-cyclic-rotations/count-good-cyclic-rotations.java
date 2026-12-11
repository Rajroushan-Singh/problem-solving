class Solution {
    public int countGoodRotations(int[] nums) {
        int n=nums.length;
        int p=0;
        // for(int k=0;k<n;k++){
        //     long sum1=0;
        //     long sum2=0;
        //     for(int i=0;i<n/2 ; i++){
        //         sum1+=nums[(i+k)%n];
        //     }
        //     for(int i=n/2;i<n;i++){
        //         sum2+=nums[(i+k)%n];
                
        //     }
        //     if(sum1<sum2){
        //             p++;
        //         }
        // }
        long total=0;
        for(int i:nums)total+=i;
        long sum1=0;
        for(int i=0;i<n/2;i++){
            sum1+=nums[i];
        }
        long sum2=0;
        for(int i=0;i<n;i++){
            sum2=total-sum1;
            if(sum1<sum2){
                p++;
            }
            sum1-=nums[i];
            sum1+=nums[(i+n/2)%n];
        }
        return p;
    }
}