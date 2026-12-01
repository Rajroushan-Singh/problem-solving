class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        // if(n==1 || s==1)return new ArrayList<>();
        List<Integer>ans=new ArrayList<>();
        boolean[] isprime=new boolean[n+1];
        Arrays.fill(isprime,true);
        isprime[0]=true;

        if(n>=1){
            isprime[1]=false;
        }
        for(int i=2;i*i<=n;i++){
            if(isprime[i]){
                for(int j=i*i;j<=n;j+=i){
                    isprime[j]=false;
                }
            }
        }
        int sum=0;
        for(int i=2;i<=n;i++){
            if(isprime[i]){
                if(sum+i<=s){
                    ans.add(i);
                    sum+=i;
                }else{
                    break;
                }
            }
        }
        return ans;
    }
}