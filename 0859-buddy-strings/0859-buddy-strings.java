class Solution {
    public boolean buddyStrings(String s, String goal) {
         if(s.length() != goal.length())
            return false;

        if(s.equals(goal)) {
            HashSet<Character> set = new HashSet<>();

            for(char ch : s.toCharArray()) {
                if(set.contains(ch))
                    return true;

                set.add(ch);
            }
            return false;
        }
        int first=-1;
        int sec=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=goal.charAt(i)){
                if(first==-1)
                first=i;
                else if(sec==-1)
                sec=i;
                else
                return false;
            }
        }
        return sec!=-1 && s.charAt(first)==goal.charAt(sec) && s.charAt(sec)==goal.charAt(first);
    }
}