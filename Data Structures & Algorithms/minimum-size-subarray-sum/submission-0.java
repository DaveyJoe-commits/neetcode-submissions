class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minSum=0, L=0;
        int length=Integer.MAX_VALUE;
        for(int R=0;R<nums.length;R++){
            minSum+=nums[R];
            while(minSum>=target){
                length = Math.min(R-L+1, length);
                minSum-=nums[L];
                L++;
            }
        }
        if(length==Integer.MAX_VALUE)
            return 0;
        return length;
    }
}