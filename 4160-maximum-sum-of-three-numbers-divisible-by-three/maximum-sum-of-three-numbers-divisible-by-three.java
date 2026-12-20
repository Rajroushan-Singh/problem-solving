class Solution {
    public int maximumSum(int[] nums) {
        // long sum=0;
        // Arrays.sort(nums);
        int n=nums.length;
        // int ans=0;
        // for(int i=n-1;i>=0;i--){
        //     sum+=nums[i];
        //     for(int j=i-1;j>=0;j--){
        //         sum+=nums[j];
        //         for(int k=j-1;k>=0;k--){
        //             if((sum+nums[k])%3==0)ans=Math.max(ans,(int)sum+(int)nums[k]);
        //             else{
        //                 continue;
        //             }
        //         }
        //         sum-=nums[j];
        //     }
        //     sum-=nums[i];
        // }
        // return ans;

            int ans=0;

        Map<Integer,List<Integer>> map=new HashMap<>();
        for(int num:nums ){
            int rem=num%3;
            map.computeIfAbsent(rem,k->new ArrayList<>()).add(num);
        }
        
        if(map.containsKey(0)){
            List<Integer> l=map.get(0);
            Collections.sort(l,Collections.reverseOrder());
            int sum=0;
            if(l.size()>=3){
                for(int i=0;i<3;i++)sum+=l.get(i);
            }
            ans=Math.max(ans,sum);
        }
        if(map.containsKey(1)){
            List<Integer> l=map.get(1);
            Collections.sort(l,Collections.reverseOrder());
            int sum=0;
            if(l.size()>=3){
                for(int i=0;i<3;i++)sum+=l.get(i);
            }
            ans=Math.max(ans,sum);
        }
        if(map.containsKey(2)){
            List<Integer> l=map.get(2);
            Collections.sort(l,Collections.reverseOrder());
            int sum=0;
            if(l.size()>=3){
                for(int i=0;i<3;i++)sum+=l.get(i);
            }
            ans=Math.max(ans,sum);
        }
        if(map.containsKey(0) && map.containsKey(1) && map.containsKey(2)){
            List<Integer> l0=map.get(0);
            List<Integer> l1=map.get(1);
            List<Integer> l2=map.get(2);
            Collections.sort(l0,Collections.reverseOrder());
            Collections.sort(l1,Collections.reverseOrder());
            Collections.sort(l2,Collections.reverseOrder());
            int sum=l0.get(0)+l1.get(0)+l2.get(0);
            ans=Math.max(ans,sum);
        }
        return ans;
    }
}