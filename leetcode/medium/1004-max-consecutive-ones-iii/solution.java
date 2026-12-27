class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length,l=0,r=0,z=0;
        int maxlength=0;
        while(r<n){
            if(nums[r]==0){
                z++;
            }
            while(z>k){
                if(nums[l]==0){
                    z--;
                }
                l++;
            }
            if(z<=k){
                maxlength=Math.max(maxlength,r-l+1);
            }
            r++;
        }
        return maxlength;
        
    }
}