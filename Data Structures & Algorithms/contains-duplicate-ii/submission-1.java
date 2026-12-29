class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // if(nums.length==1)
        //     return false;
        Set<Integer> window = new HashSet<>();
        int L=0;
        window.add(nums[L]);
        for(int R=1;R<nums.length;R++){
            if((R-L)>k){
                window.remove(nums[L]);
                L++;
            }
            if(!window.add(nums[R]))
                return true;
        }
        return false;
    }
}