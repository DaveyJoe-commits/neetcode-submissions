class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> duplicateSet = new HashSet<>();
        for(int num : nums){
            if(!duplicateSet.add(num))
                return true;
        }
        return false;
    }
}