class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxNum = 0;
        int currentMax = 0;
        for(int num : nums){
            currentMax = (num == 1) ? currentMax + 1 : 0;
            maxNum = Math.max(maxNum, currentMax); 
        }
        return maxNum;
    }
}