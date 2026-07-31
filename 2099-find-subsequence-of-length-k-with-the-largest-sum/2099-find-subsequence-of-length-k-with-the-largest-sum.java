class pair implements Comparable<pair>{
    int n;
    int k;
    pair(int n,int k){
        this.n=n;
        this.k=k;
    }
    @Override
    public int compareTo(pair p){
       return  this.n-p.n;
    }
}
class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<pair> pq=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            pq.add(new pair(nums[i],i));
            if(pq.size()>k)
            pq.remove();
        }
        int arr[]=new int[k];
        List<pair> l=new ArrayList<>();
        while(pq.size()>0)
        l.add(pq.remove());
        l.sort((a,b)-> a.k-b.k);
        for(int i=0;i<arr.length;i++)
        arr[i]=l.get(i).n;
        return arr;
        
    }
}