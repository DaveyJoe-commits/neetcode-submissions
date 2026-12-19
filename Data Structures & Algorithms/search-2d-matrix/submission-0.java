class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix.length-1;
        while(left<=right){
            int mid = (left + right)/2;
            int[] arr = matrix[mid];
            if((arr[0] <= target) && (target <= arr[arr.length-1])){
                return binarySearch(arr, target);// make sure to return a boolean value
            }
            else if(target < arr[0]){
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        return false;
    }

    public boolean binarySearch(int[] arr, int target){
        int left = 0;
        int right = arr.length-1;
        while(left<=right){
            int mid = (left + right)/2;
            if(arr[mid] == target){
                return true;
            }
            else if(arr[mid] < target){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return false;
    }
}
