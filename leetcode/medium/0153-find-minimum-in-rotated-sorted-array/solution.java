class Solution {
    public int findMin(int[] a) {
        int low=0,high=a.length-1,ans1=Integer.MAX_VALUE;
        int ans2=Integer.MAX_VALUE;
        while(low<=high){
            int mid=(low+high)/2;
            if(a[low]<=a[mid]){
                ans1=Math.min(a[low],ans1);
                low=mid+1;
            }
            else{
                ans2=Math.min(a[mid],ans2);
                high=mid-1;
                
            }
        }
        return Math.min(ans1,ans2);
        
    }
}