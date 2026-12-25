class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count = 0;

        for (int len = 1; len <= nums.length; len++) {
            for (int start = 0; start <= nums.length - len; start++) {

                int product = 1;

                for (int i = start; i < start + len; i++) {
                    product *= nums[i];
                    if (product >= k)
                        break;
                }

                if (product < k)
                    count++;
            }
        }

        return count;
    }
}
