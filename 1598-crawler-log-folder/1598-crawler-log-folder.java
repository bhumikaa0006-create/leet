class Solution {
    public int minOperations(String[] logs) {
        int n=logs.length;
        Stack<String> st=new Stack<>();
        for(int i=0;i<n;i++){
            String s=logs[i];
            if(s.equals("./"))
            continue;
            else if(s.equals("../")){
               if(st.size()==0)
               continue;
               else
                st.pop();
            }
            else
            st.push(s.substring(0,s.length()-1));
        }
        return st.size();
    }
}