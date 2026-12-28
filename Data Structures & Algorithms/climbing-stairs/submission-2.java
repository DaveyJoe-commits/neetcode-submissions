class Solution {
    public int climbStairs(int n) {
        Map<Integer, Integer> cache = new HashMap<>();
        // return dfsCount(n, cache);
        return bottumUpStairs(n);
    }

    public int bottumUpStairs(int n){
        if(n<=2)
            return n;
        int[] arr = new int[]{1,2};
        int i = 3;
        while(i<=n){
            int temp = arr[1];
            arr[1] = arr[1] + arr[0];
            arr[0] = temp;
            i++;
        }
        return arr[1];
    }

    public int dfsCount(int n, Map<Integer, Integer> cache){
        if(cache.get(n)!=null)
            return cache.get(n);
        int count = 0;
        if(n==0)
            return 1;
        if(n<0){
            return 0;
        }

        cache.put(n-1, dfsCount(n-1, cache));
        count += cache.get(n-1);
        cache.put(n-2, dfsCount(n-2, cache));
        count += cache.get(n-2);
        return count;
    }
}
