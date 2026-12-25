class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlength=0;
        for(int i=0;i<nums.length;i++){
            int z=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==1){
                    z++;
                    maxlength=Math.max(maxlength,j-i+1);
                }
                else{
                    break;
                }

            }
        }
        return maxlength;
    }
}