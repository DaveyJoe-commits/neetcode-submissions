class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxNum = 0;
        int currentMax = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == 0){
                if (currentMax > maxNum) maxNum = currentMax;
                currentMax = 0;
                continue;
            }
            currentMax++; 
        }
        if(currentMax > maxNum) maxNum = currentMax;
        return maxNum;
    }
}