class Solution {
    public int[][] kClosest(int[][] points, int k) {
        if(points.length == 0){return points;}
        int[][] result = new int[k][2];
        quickSelect(0,points.length-1,points, k);
        for(int i=0;i<k;i++){
            result[i] = points[i];
        }
        return result;
    }
    public void quickSelect(int start, int end, int[][] arr, int index){
        if(start == end || end<start) return;
        double pivot = arr[end][0]*arr[end][0] + arr[end][1]*arr[end][1];
        int j=start;
        for(int i=start; i<end;i++){
            if(arr[i][0]*arr[i][0] + arr[i][1]*arr[i][1]<pivot){
                int[] temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }
        int[] temp = arr[j];
        arr[j] = arr[end];
        arr[end] = temp;
        if((j+1)==index){
            return;
        }
        else if((j+1)<index){
            quickSelect(j+1, end, arr, index);
        }
        else{
            quickSelect(start, j-1, arr, index);
        }
    }
}
