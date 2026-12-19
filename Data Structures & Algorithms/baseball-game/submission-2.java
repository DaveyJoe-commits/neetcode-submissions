class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> record = new ArrayDeque<Integer>();
        int result = 0;
        for(String oper : operations){
            if(oper.equals("+")){
                int prevTail = record.pop();
                int newTail = record.peek() + prevTail;
                // newTail += prevTail;
                record.push(prevTail);
                record.push(newTail);
                result += newTail;
            }
            else if(oper.equals("D")){
                int newTail = record.peek();
                newTail *= 2;
                record.push(newTail);
                result += newTail;
            }
            else if(oper.equals("C")){
                int prevTail = record.pop();
                result -= prevTail;
            }
            else{
                record.push(Integer.parseInt(oper));
                result += Integer.parseInt(oper);
            }
        }
        return result;
    }
}