class Solution {
    public int maxProduct(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<nums.length;i++)
        pq.add(nums[i]);
        int t1=pq.remove();
        int t2=pq.remove();
        return (t1-1)*(t2-1);
    }
}