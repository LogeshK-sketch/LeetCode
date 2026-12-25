class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        Arrays.sort(nums);
        int j = 0;

        for(int i = nums[0]; i<nums[nums.length-1] && j<nums.length; i++){
            if(nums[j] == i) {
                j++;
                continue;
            }
            arr.add(i);
        }
        return arr;
    }
}
