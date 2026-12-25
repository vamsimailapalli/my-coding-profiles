class Solution {
    public int maxScore(int[] cardpoints, int k) {
        int lsum=0,rsum=0,maxsum=0;
        int n=cardpoints.length;
        for(int i=0;i<k;i++){
            lsum=lsum+cardpoints[i];
            maxsum=lsum;
        }
        int r=n-1;
        for(int i=k-1;i>=0;i--){
            lsum=lsum-cardpoints[i];
            rsum=rsum+cardpoints[r];
            r=r-1;
            maxsum=Math.max(maxsum,lsum+rsum);

        }
        return maxsum;
        
    }
}