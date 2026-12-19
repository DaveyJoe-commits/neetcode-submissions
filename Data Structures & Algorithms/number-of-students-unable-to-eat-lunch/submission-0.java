class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> studentsQueue = new ArrayDeque<Integer>();
        Deque<Integer> sandwichesQueue = new ArrayDeque<Integer>();
        for(int student : students){
            studentsQueue.add(student);
        }
        for(int sandwich : sandwiches){
            sandwichesQueue.add(sandwich);
        }
        int passes = 0;
        while(passes!=studentsQueue.size()){
            int cur = studentsQueue.remove();
            if(cur == sandwichesQueue.peek()){
                sandwichesQueue.pop();
                passes = 0;
            }
            else{
                studentsQueue.add(cur);
                passes++;
            }
        }
        return passes;
    }
}