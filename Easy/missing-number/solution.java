class Solution {
    public int missingNumber(int[] nums) {
        int len = nums.length;
        boolean[] arr = new boolean[len+1];
        for(int i:nums){
            arr[i] = true;
        }
        for(int i = 1; i<=len; i++){
            if(arr[i]!=true){
                return i;
            }
        }
        return 0;
    }
}
