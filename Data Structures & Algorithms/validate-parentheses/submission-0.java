class Solution {
    public boolean isValid(String s) {
       Deque<Character> parantheses = new ArrayDeque<Character>();
       Map<Character, Character> combinations = new HashMap<Character, Character>();
       combinations.put(')','(');
       combinations.put('}','{');
       combinations.put(']','[');

       for(char c : s.toCharArray()){
        if(!combinations.containsKey(c)){
            parantheses.push(c);
        }
        else{
            if(combinations.get(c).equals(parantheses.peek())){
                parantheses.pop();
            }
            else {return false;}
        }
       }
       return parantheses.isEmpty();
    }
}
