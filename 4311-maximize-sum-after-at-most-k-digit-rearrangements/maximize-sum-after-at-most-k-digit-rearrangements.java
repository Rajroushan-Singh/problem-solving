class Solution {
    public long maximizeSum(int[] nums, int k) {
        int n=nums.length;
        Integer[] gain=new  Integer[n];
        long ans=0;
        for(int i=0;i<n;i++){
            int num=nums[i];
            int max=findmax(num);
            ans+=num;
            gain[i]=max-num;
        }
        Arrays.sort(gain, Collections.reverseOrder());
        for(int i=0;i<k;i++){
            ans+=gain[i];
        }
        return ans;

    }
    public int findmax(int num){
        char[] arr=String.valueOf(num).toCharArray();
        Arrays.sort(arr);
        int max=0;
        for(int i=0;i<arr.length;i++){
            max=max*10+(arr[arr.length-i-1]-'0');
        }
        return max;

    }
}