class Solution {
    public int totalFruit(int[] fruits) {
        int ans=0;
        Map<Integer,Integer> map=new HashMap<>();
        int start=0;
        int n=fruits.length;
        for(int end=0;end<n;end++){
            map.put(fruits[end],map.getOrDefault(fruits[end],0)+1);
            while(map.size()>2){
                map.put(fruits[start],map.getOrDefault(fruits[start],0)-1);

                if(map.getOrDefault(fruits[start],0)==0){
                    map.remove(fruits[start]);
                }
                start++;
                
            }
            ans=Math.max(ans,end-start+1);
            // int s=0;
            // for(int x:map.values())s+=x;
            // ans=Math.max(ans,s);
            
        }
        return ans;
    }
}