class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen = new HashSet<>();
        int L=0;
        int length = Integer.MIN_VALUE;
        char[] characters = s.toCharArray();
        for(int R=0;R<characters.length;R++){
            while(!seen.add(characters[R])){
                seen.remove(characters[L]);
                L++;
            }
            length = Math.max(R-L+1, length);
        }
        return length = (length==Integer.MIN_VALUE) ? 0 : length;
    }
}
