class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i<matrix.length; i++){
            if(BinarySearch(matrix[i],matrix[i].length-1,0,target)){
                return true;
            }
        }
        return false;
    }
    public static boolean BinarySearch(int[] arr, int high, int low, int target){
        int mid = (high+low)/2;
        if (low > high) return false;
        if (arr[mid] < target) return BinarySearch(arr, high, mid+1, target);
        if (arr[mid] > target) return BinarySearch(arr, mid-1, low, target);
        if (arr[mid] == target) return true;
        return false;
    }
}
