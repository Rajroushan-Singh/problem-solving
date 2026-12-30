class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int ans=0;
        int start=0;
        int maxfreq=0;
        int[] freq=new int[26];
        for(int end=0;end<n;end++){
            char ch=s.charAt(end);
            freq[ch-'A']++;
            maxfreq=Math.max(maxfreq,freq[ch-'A']);
            // for(int i=0;i<26;i++){
                // maxfreq=Math.max(maxfreq,freq[i]);
            // }
            while(k<(end-start+1)-maxfreq){
                char c=s.charAt(start);
                freq[c-'A']--;
                start++;
                
            }
            ans=Math.max(ans,(end-start+1));
        }
        return ans;
    }
}