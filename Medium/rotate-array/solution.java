class Solution {
    public void rotate(int[] nums, int k) {

        k = k%nums.length;
        int[] arr = new int[nums.length];
        int j = 0;
        for(int i = nums.length-k; i<nums.length; i++){
            arr[j++] = nums[i];
        }

        for(int i = 0; i<nums.length-k; i++){
            arr[j++] = nums[i];
        }

        System.arraycopy(arr, 0, nums, 0, nums.length);
    }
}
