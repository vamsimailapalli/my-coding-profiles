class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlength=0;
        
            int z=0;
            for(int j=0;j<nums.length;j++){
                if(nums[j]==1){
                    z++;
                    maxlength=Math.max(maxlength,z);
                }
                else{
                    z=0;
                }

            
        }
        return maxlength;
    }
}