class Solution {
    public int minOperations(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int nu=nums.length;
        for(int i=nu-1;i>=0;--i){
            int n=nums[i];
            if(set.contains(n)){
                int l=i+1;
                return ((l/3)+((l%3)!=0 ? 1 :0));
            }
            else set.add(n);
        }
        return 0;
    }
}