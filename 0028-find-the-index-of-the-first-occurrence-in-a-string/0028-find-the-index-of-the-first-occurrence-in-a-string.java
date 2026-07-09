class Solution {
    public int strStr(String haystack, String needle) {
        for(int i=0;i<haystack.length()-needle.length()+1;i++){
            int j=i;
            String s="";
            for(int k=0;k<needle.length();k++){
                s+=haystack.charAt(j);
                j++;
            }
            if(s.equals(needle))
            return i;
        }
        return -1;
    }
}