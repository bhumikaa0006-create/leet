class Solution {
    public int thirdMax(int[] nums) {
        int temp;
      for(int i=0;i<nums.length-1;i++){
        for(int j=0;j<nums.length-1-i;j++){
            if(nums[j]==nums[j+1])
            continue;
            if(nums[j]>nums[j+1]){
                temp=nums[j];
                nums[j]=nums[j+1];
                nums[j+1]=temp;
            }
        }
      }
     int count=1;
     int prev=nums[nums.length-1];
     for(int i=nums.length-2;i>=0;i--){
        if(nums[i]!=prev){
            count++;
            prev=nums[i];
        }
        if(count==3)
        return prev;
     }
     return nums[nums.length-1];
    }
}