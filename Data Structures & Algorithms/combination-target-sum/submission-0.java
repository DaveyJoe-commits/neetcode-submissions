class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        backTracked(nums, target, 0, result, temp, 0);
        return result;
    }

    public void backTracked(int[] nums, int target, int currSum, List<List<Integer>> result, List<Integer> temp, int currIdx){
        if(currSum == target){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(currSum >= target){
            return;
        }

        while(currIdx<nums.length){
            temp.add(nums[currIdx]);
            backTracked(nums, target, currSum+nums[currIdx], result, temp, currIdx);
            temp.remove(temp.size()-1);
            currIdx++;
        }
        return;
    }
}
