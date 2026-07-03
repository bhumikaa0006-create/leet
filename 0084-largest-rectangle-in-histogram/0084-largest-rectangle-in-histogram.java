class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int pse[]=new int[n];
        int nse[]=new int[n];
        pse[0]=-1;
        nse[n-1]=n;
        Stack<Integer> st=new Stack<>();
        st.push(0);
        for(int i=1;i<n;i++){
            while(st.size()>0 && heights[st.peek()]>=heights[i])
            st.pop();
            if(st.size()==0)
            pse[i]=-1;
            else
            pse[i]=st.peek();
            st.push(i);
        }
        Stack<Integer> st2=new Stack();
        st2.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(st2.size()>0 && heights[st2.peek()]>heights[i])
            st2.pop();
            if(st2.size()==0)
            nse[i]=n;
            else
            nse[i]=st2.peek();
            st2.push(i);
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            max=Math.max(max,heights[i]*(nse[i]-pse[i]-1));
        }
        return max;
    }
}