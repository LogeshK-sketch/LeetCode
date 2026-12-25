class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int len = numbers.length;

        for (int i = 0; i<len-1; i++){
            int rem = target-numbers[i];
            int low = i+1;
            int high = len-1;
            while (low <= high){
                int mid = low + (high-low)/2;

                if (numbers[mid] < rem) low = mid+1;
                else if (numbers[mid] > rem) high = mid-1;
                else return new int[] {i+1,mid+1};
            }
        }
        return new int[] {0,0};
    }
}
