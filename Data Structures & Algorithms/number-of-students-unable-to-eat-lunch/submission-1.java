class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int allStudents = students.length;
        int[] countPerSandwich = new int[2];
        for(int i=0;i<allStudents;i++){
            countPerSandwich[students[i]]++;
        }
        for(int sandwich : sandwiches){
            if(countPerSandwich[sandwich]>0){
                countPerSandwich[sandwich]--;
                allStudents--;
            }
            else{
                break;
            }
        }
        return allStudents;
    }
}