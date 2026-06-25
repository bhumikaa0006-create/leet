class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> less=new ArrayList<>();
        ArrayList<Integer> eq=new ArrayList<>();
        ArrayList<Integer> great=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot)
            less.add(nums[i]);
            else if(nums[i]==pivot)
            eq.add(nums[i]);
            else
            great.add(nums[i]);
        }
        int idx=0;
        for(int i=0;i<less.size();i++)
        nums[idx++]=less.get(i);
        for(int i=0;i<eq.size();i++)
        nums[idx++]=eq.get(i);
        for(int i=0;i<great.size();i++)
        nums[idx++]=great.get(i);
        return nums;
    }
}