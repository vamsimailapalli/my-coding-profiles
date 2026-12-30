class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return getsub(nums,k)-getsub(nums,k-1);
    }
    public int getsub(int[] nums,int k){
        int l=0,r=0,c=0,s=0;
        while(r<nums.length){ 
            s=s+nums[r]%2;
            while(s>k){
                s=s-nums[l]%2;
                l++;
            }
            c=c+r-l+1;
            r++;

        }
        return c;
    }
}