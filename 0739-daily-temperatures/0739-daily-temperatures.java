class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int ar[]=new int[temperatures.length];
        Stack<Integer> st=new Stack<>();
        st.push(temperatures.length-1);
        ar[temperatures.length-1]=0;
        for(int i=temperatures.length-2;i>=0;i--){
            while(st.size()>0 && temperatures[st.peek()]<=temperatures[i])
            st.pop();
            if(st.size()==0)
            ar[i]=0;
            else
            ar[i]=st.peek()-i;
            st.push(i);
        }
        return ar;
    }
}