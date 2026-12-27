class Solution {
    public int sumOfPrimesInRange(int n) {
        int num=n;
        int rev =0;
        int ans=0;
        while(num!=0){
            int d=num%10;
            rev=rev*10+d;
            num=num/10;
        }
        System.out.print(rev);
        for(int i=Math.min(n,rev);i<=Math.max(n,rev);i++){
            boolean isprime=true;
            if(i<=1)continue;
            // else if(i==2)ans+=i;
            
                for(int j=2;j*j<=i ;j++){
                    if(i%j==0){isprime=false;break;}
                
                }
            

            
            if(isprime)ans+=i;
        }
        return ans;
    }
}