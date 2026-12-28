class Solution {
    public int rob(int[] nums) {
        int maxMoneyStolen = 0;
        Map<Integer, Integer> cache = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int currentMoney = moneyStolenFrom(nums, i, cache);
            maxMoneyStolen = (currentMoney>maxMoneyStolen) ? currentMoney : maxMoneyStolen;
        }
        return maxMoneyStolen;
    }

    public int moneyStolenFrom(int[] arr, int index, Map<Integer, Integer> cache){
        if(cache.get(index)!=null)
            return cache.get(index);
        if(index>arr.length-1)
            return 0;
        cache.put(index, Math.max(arr[index]+moneyStolenFrom(arr,index+2,cache), moneyStolenFrom(arr,index+1,cache)));
        return cache.get(index);
    }
}
