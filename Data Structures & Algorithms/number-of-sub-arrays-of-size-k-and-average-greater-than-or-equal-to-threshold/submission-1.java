class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0;
        int count=0;
        int L=0;
        for(int R=0;R<arr.length;R++){
            sum+=arr[R];
            if((R-L+1)>k){
                sum -= arr[L];
                L++;
            }
            if((R-L+1==k) && (sum/k>=threshold))
                count++;
        }
        return count;
    }
}