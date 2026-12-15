class Solution {
    public List<String> generateValidStrings(int n, int k) {
        List<String> ans=new ArrayList<>();
        fn(0,n,k,0,"",ans);
        return ans;
    }
    public void fn(int i,int n,int k,int cost,String s,List<String> ans){
        if(i==n){
            ans.add(s);
            return ;
        }
        fn(i+1,n,k,cost,s+"0",ans);
        if(cost+i<=k && (i==0 || s.charAt(i-1)!='1' )){
            fn(i+1,n,k,cost+i,s+"1",ans);
        }
    }
}