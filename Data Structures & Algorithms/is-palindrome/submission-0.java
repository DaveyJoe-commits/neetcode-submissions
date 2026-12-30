class Solution {
    public boolean isPalindrome(String s) {
        int R = s.length()-1, L=0;
        while(L<R){
            while(L<R && !Character.isLetterOrDigit(s.charAt(L))){
                L++;
            }
            while(L<R && !Character.isLetterOrDigit(s.charAt(R))){
                R--;
            }
            if(Character.toLowerCase(s.charAt(L))!=Character.toLowerCase(s.charAt(R)))
                return false;
            R--;
            L++;
        }
        return true;
    }
}
