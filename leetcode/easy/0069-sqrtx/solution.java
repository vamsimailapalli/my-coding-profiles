class Solution {
    public int mySqrt(int x) {
        long low=1;
        long high=x;
            int ans=0;
        while(low<=high){
            long mid=(low+high)/2;
            long s=mid*mid;
            if(s==x){
                return (int)mid;
            }
            else if(s<x){
                ans=(int)mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
        
    }
}