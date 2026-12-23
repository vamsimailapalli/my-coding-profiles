class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();
        for(int num:nums1){
            set1.add(num);
        }
        for(int num:nums2){
            if(set1.contains(num))
            set2.add(num);
        }
        List<Integer>list=new ArrayList<>(set2);
        int res[]=new int[set2.size()];
        for(int i=0;i<set2.size();i++){
            res[i]=list.get(i);
        }
        return res;
        
    }
}