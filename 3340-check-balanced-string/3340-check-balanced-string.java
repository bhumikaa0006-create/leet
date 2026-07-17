class Solution {
    public boolean isBalanced(String num) {
        int se=0,so=0;
        for(int i=0;i<num.length();i++){
           if(i%2==0)
           so+=num.charAt(i)-'0';
           else
           se+=num.charAt(i)-'0';
        }
        if(se==so)
        return true;
        else return false;
    }
}