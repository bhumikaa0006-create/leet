class Solution {
    public int smallestRangeI(int[] nums, int k) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
         int max2=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]-k);
            min=Math.min(min,nums[i]+k);
            max2=Math.max(0,max-min);
        }
        return max2;
    }
}