class Solution {
    public int missingNumber(int[] nums) {
        int len = nums.length;
        int sum1 = 0,sum2 = 0;
        for(int i:nums){
            sum1 += i;
        }
        for(int i = 0; i <= len; i++){
            sum2 += i;
        }
        return sum2-sum1;
    }
}
