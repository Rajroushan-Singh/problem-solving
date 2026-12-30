class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int start=0;
        int ans=0;
        Set<Character> set=new HashSet<>();
        for(int end=0;end<n;end++){
            char ch=s.charAt(end);
            while(set.contains(ch)){
                set.remove(s.charAt(start));
                start++;
            }            
            set.add(ch);

            ans=Math.max(ans,end-start+1);
            // set.remove(s.charAt(start));
            

        } 
        return ans;
    }
}