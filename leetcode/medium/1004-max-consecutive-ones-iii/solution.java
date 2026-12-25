class Solution {
    public int longestOnes(int[] nums, int k) {
        int maxlength=0,z=0;
        for(int i=0;i<nums.length;i++){
            z=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==0){
                    z++;
                }
                if(z<=k){
                    maxlength=Math.max(maxlength,j-i+1);
                }
            }
        }
        return maxlength;
        
    }
}