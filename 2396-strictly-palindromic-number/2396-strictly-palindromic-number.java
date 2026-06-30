class Solution {
    public boolean isStrictlyPalindromic(int n) {
        for(int i=2;i<=n-2;i++){
            int m=n;
            int h=0;
            int p=1;
            while(m>0){
                int d=m%i;
                h=h+d*p;
                p=p*10;
                m=m/i;
            }
if(!isPalindrome(h))
return false;
        }
        return true;
    }
    // int reverse(int n){
    //     int r=0;
    //     while(n>0){
    //         r=r*10+n%10;
    //         n=n/10;
    //     }
    //     return r;
    // }
    boolean isPalindrome(int n){
        String s=Integer.toString(n);
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))
            return false;
            i++;
            j--;
        }
        return true;
    }
}