class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int R=numbers.length-1, L=0;
        while(L<R){
            if(numbers[L] + numbers[R] == target){
                return new int[]{L+1,R+1};
            }
            else if(numbers[L] + numbers[R] < target){
                L++;
            }
            else{
                R--;
            }
        }
        return new int[]{};
    }
}
