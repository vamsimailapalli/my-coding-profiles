class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int maxsum=0;
        for(int i=0;i<n;i++){
        int[]hash=new int[256];

            for(int j=i;j<n;j++){
                char c=s.charAt(j);
                if(hash[c]==1){
                    break;
                }
                maxsum=Math.max(maxsum,j-i+1);
                hash[c]=1;
                

            }
        }
        return maxsum;
        
    }
}