class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int result = 0;
        int max = 0;
        for(int i=0; i<piles.length; i++){
            if (piles[i]>max)
                max = piles[i];
        }
        int right = max;
        result = max;
        int left = 1;

        while(left <= right){
            int mid = left + (right - left)/2;
            long hours = 0;
            for(int i=0; i<piles.length; i++){
                hours += (piles[i] + (long)mid - 1)/mid;
            }
            if(hours > h){
                left = mid + 1;
            }
            else{
                result = mid;
                right = mid - 1;
            }
        }
        return result;
    }
}
