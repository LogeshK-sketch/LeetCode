class Solution {
    public int firstMissingPositive(int[] nums) {
        int len = nums.length;

        for (int i = 0; i<len; i++){
            while (nums[i] > 0 && nums[i] <= len && nums[nums[i] - 1] != nums[i]){
                int correct = nums[i]-1;
                int t = nums[correct];
                nums[correct] = nums[i];
                nums[i] = t;
            }
        }

        for (int i = 0; i<len; i++){
            if (nums[i] != i+1){
                return i+1;
            }
        }

        return len+1;
    }
}
