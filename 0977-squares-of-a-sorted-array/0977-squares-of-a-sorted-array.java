class Solution {
    public int[] sortedSquares(int[] nums) {
        int l=0,r=nums.length-1,p=nums.length-1;
        int rt[]=new int[nums.length];
        while(l<=r){
            int ltsq=nums[l]*nums[l];
            int rtsq=nums[r]*nums[r];
            if(ltsq>rtsq){
            rt[p--]=ltsq;
            l++;}
            else{
                rt[p--]=rtsq;
                r--;
            }
        }
        return rt;
    }
}