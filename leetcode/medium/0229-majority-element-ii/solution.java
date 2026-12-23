class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int i:nums){
            int count=map.getOrDefault(i,0);
        if(count>nums.length/3 && !ans.contains(i)){
        ans.add(i);
        }

        }
        return ans;
        
    }
}