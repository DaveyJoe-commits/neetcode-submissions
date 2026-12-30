class NumArray {
    int[] prefix;
    public NumArray(int[] nums) {
        prefix = new int[nums.length];
        int total = 0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
            prefix[i] = total;
        }
    }
    
    public int sumRange(int left, int right) {
        int leftPrefix = (left-1<0) ? 0 : prefix[left-1];
        return prefix[right] - leftPrefix;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */