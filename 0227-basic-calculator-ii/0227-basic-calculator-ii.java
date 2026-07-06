class Solution {
    public int calculate(String s) {
        Stack<Integer> st=new Stack<>();
        int l=s.length();
        int cn=0;
        char op='+';
        for(int i=0;i<l;i++){
            char c=s.charAt(i);
            if(Character.isDigit(c))
            cn=cn*10+(c-'0');
            if((!Character.isDigit(c)&&c!=' ')||i==l-1){
                if(op=='+')
                st.push(cn);
                else if(op=='-')
                st.push(-1*cn);
                else if(op=='*')
                st.push(st.pop()*cn);
                else
                st.push(st.pop()/cn);
                cn=0;
                op=c;
            }
        }
        int r=0;
        while(st.size()>0){
            r+=st.pop();
        }
        return r;
    }
}