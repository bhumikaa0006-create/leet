class Solution {
    public int getLucky(String s, int k) {
        String alphabets="abcdefghijklmnopqrstuvwxyz";
        String r="";
        for(int i=0;i<s.length();i++){
            int j=0;
           while(s.charAt(i)!=alphabets.charAt(j))j++;
            r+=(j+1);
        }
       int n=0;
        for(int i=0;i<k;i++){
            
            int sum=0;
          for(int j=0;j<r.length();j++)
          sum+=r.charAt(j)-'0';
            n=sum;
            r=Integer.toString(n);
        }
        return n;
    }
}