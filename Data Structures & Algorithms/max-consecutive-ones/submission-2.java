class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxNum = 0;
        int currentMax = 0;
        for(int i=0; i<nums.length; i++){
            currentMax = (nums[i] == 1) ? currentMax + 1 : 0;
            maxNum = Math.max(maxNum, currentMax); 
        }
        return maxNum;
    }
}