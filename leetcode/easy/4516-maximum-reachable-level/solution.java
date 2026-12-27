class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int a;
        while(x<100){
            if(x<70){
                a=fastRate;
            }
            else{
                a=slowRate;
            }
            if(t>=a){
                t=t-a;
                x++;
            }
            else{
                break;
            }
        }
        return x;
    }
}