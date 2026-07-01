class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.size()!=0&&(s.charAt(i)==st.peek()))
            st.pop();
            else
            st.push(s.charAt(i));
        }
        Stack<Character> st2=new Stack<>();
        while(st.size()>0)
        st2.push(st.pop());
        String r="";
        while(st2.size()>0)
        r+=st2.pop();
        return r;
    }
}