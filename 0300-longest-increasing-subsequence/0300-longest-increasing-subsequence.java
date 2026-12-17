class Solution {
    public int lengthOfLIS(int[] nums) {
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(ans.size()==0 || nums[i]>ans.get(ans.size()-1))
            ans.add(nums[i]);
            else
            replace(nums[i],ans);
        }
        return ans.size();
    }
    public void replace(int ele,ArrayList<Integer> ans){
        int lo=0,hi=ans.size()-1,lb=-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;
            if(ele<=ans.get(mid)){
                lb=mid;
                hi=mid-1;
            }
            else
            lo=mid+1;
        }
        ans.set(lb,ele);
    }
}