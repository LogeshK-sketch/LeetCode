class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] idx = new int[2];
        Arrays.fill(idx,-1);
        for (int i = 0; i<nums.length; i++){
            if (nums[i] == target){
                idx[0] = i;
                break;
            }
        }
        for (int i = 0; i<nums.length; i++){
            if (nums[i] == target) idx[1] = i;
        }
        return idx;
    }
}
