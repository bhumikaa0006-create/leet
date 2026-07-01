class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<operations.length;i++){
            // if(Character.isDigit(operations[i].charAt(0)))
            // st.push(Integer.parseInt(operations[i]));
            int j=0;
            while(j<operations[i].length()){
                if(Character.isDigit(operations[i].charAt(j))){
                st.push(Integer.parseInt(operations[i]));
                break;
                }
                j++;
            }
            if(operations[i].equals("C"))
            st.pop();
            else if(operations[i].equals("D")){
                int n=st.peek()*2;
                
                st.push(n);
            }
            else if(operations[i].equals("+")){
                int n1=st.pop();
                int n2=0;
                if(st.size()!=0) n2=st.pop();
                int s=n1+n2;
                st.push(n2);
                st.push(n1);
                st.push(s);
            }
            else
            continue;
        }
        int s=0;
        while(st.size()>0){
            s+=st.pop();
        }
        return s;
    }
}