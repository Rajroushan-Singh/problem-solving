class Solution {
    public boolean completePrime(int num) {
        char[] d=String.valueOf(num).toCharArray();
        int[] pre=new int[d.length];
        pre[0]=d[0]-'0';
        for(int i=1;i<d.length;i++){
            pre[i]=pre[i-1]*10+(d[i]-'0');
        } 
        for(int i=0;i<pre.length;i++){
            if(!check(pre[i]))return false;
        }


        int[] suff=new int[d.length];
        int pow=10;
        suff[d.length-1]=d[d.length-1]-'0';
        for(int i=d.length-2;i>=0;i--){
            suff[i]=(d[i]-'0')*pow+suff[i+1];
            pow*=10;
        }
        // int n=0;
        for(int i=0;i<d.length;i++){
            if(!check(suff[i]))return false;
        }
        return true;
    }
    public boolean check(int x){
        if(x<2)return false;
        for(int i=2;i<=x/2;i++){
            if(x%i==0){return false;}
        }
        return true;
    }
}