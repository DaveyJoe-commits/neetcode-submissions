class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> complimentMap = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(complimentMap.containsKey(target-nums[i])){
                return new int[]{complimentMap.get(target-nums[i]), i};
            }
            else{
                complimentMap.put(nums[i], i);
            }
        }
        return new int[]{};
    }
}
