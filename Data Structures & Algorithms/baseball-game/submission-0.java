class Solution {
    public int calPoints(String[] operations) {
        List<Integer> record = new ArrayList<Integer>();
        int result = 0;
        for(String c : operations){
            if(c.equals("+")){
                record.add(record.get(record.size()-1) + record.get(record.size() - 2)); 
            }
            else if(c.equals("D")){
                record.add(record.get(record.size()-1) * 2);
            }
            else if(c.equals("C")){
                record.remove(record.get(record.size()-1));
            }
            else{
                record.add(Integer.parseInt(c));
            }
        }
        for(Integer num : record){
            result+=num;
        }
        return result;
    }
}