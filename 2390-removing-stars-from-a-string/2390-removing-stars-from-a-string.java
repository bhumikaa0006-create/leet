class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='*'){
                if(st.size()!=0)
                st.pop();
            }
            else
            st.push(s.charAt(i));
        }
        String r="";
        Stack<Character> st2=new Stack<>();
        while(st.size()>0){
            st2.push(st.pop());
        }
        while(st2.size()>0)
        r+=st2.pop();
        return r;
    }
}