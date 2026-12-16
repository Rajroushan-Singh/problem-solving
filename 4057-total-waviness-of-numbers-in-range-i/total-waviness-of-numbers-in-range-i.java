class Solution {
    public int totalWaviness(int num1, int num2) {
        int wave=0;

        for(int i=num1;i<=num2;i++){
            String s=String.valueOf(i);
            int len=s.length();
            if(len<=2)continue;
            
            for(int k=1;k<len-1;k++){
                int a=s.charAt(k-1)-'0';
                int b=s.charAt(k)-'0';
                int c=s.charAt(k+1)-'0';
                if((a<b && b>c ) || (a>b && b<c)){wave++;}
            }
        }
        return wave;
    }
}