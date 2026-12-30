class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmost(nums,goal)-atmost(nums,goal-1);
    }
    public int atmost(int[] nums,int goal){
        if(goal<0)
        return 0;
        int l=0,r=0,s=0,c=0;
        while(r<nums.length){
            s=s+nums[r];
            while(s>goal){
                s=s-nums[l];
                l++;
            }
            c=c+r-l+1;
            r++;

        }
        return c;
        
    }
}