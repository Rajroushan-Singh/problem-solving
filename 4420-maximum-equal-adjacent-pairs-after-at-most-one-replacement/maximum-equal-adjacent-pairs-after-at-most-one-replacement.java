class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {
        Map<String,Integer> map=new HashMap<>();
        int ans=0;
        int max=0;
        int n=nums.length;
        for(int i=1;i<n;i++){
            int a=nums[i-1];
            int b=nums[i];
            if(a==b){
                ans++;
            }else{
                String s=Math.min(a,b)+","+Math.max(a,b);
                int c=map.getOrDefault(s,0)+1;
                map.put(s,c);
                max=Math.max(max,c);
            }
        }
        return ans+max;
        
    }
}