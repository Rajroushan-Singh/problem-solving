class Solution {
    public long maxPoints(int[] technique1, int[] technique2, int k) {
        int n=technique1.length;
        int[] diff=new int[n];
        long ans=0;
        for(int i=0;i<n;i++){
            diff[i]=technique1[i]-technique2[i];
            ans+=technique2[i];
        }
        Arrays.sort(diff);
        for(int i=n-1;i>=0;i--){
            if(i>=n-k){
                ans+=diff[i];
            }else if(diff[i]>0){
                ans+=diff[i];
            }
        }
        return ans;
    }
}