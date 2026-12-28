class Solution {
    public boolean isSubsequence(String s, String t) {
        char[] result = new char[s.length()];
        int j=0;
        for(int i=0;i<t.length() && j<s.length();i++){
            if(t.charAt(i)==s.charAt(j)){
                result[j] = t.charAt(i);
                j++;
            }
        }
        return String.valueOf(result).equals(s);
    }
}