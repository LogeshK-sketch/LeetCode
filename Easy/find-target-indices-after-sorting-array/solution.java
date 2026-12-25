class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> list = new ArrayList<>();
        
        int pos = 0;
        int count = 0;

        for (int i = 0; i<nums.length; i++){
            if (nums[i] < target) pos +=1 ;
            else if(nums[i] == target) count += 1;
        }

        for (int i = pos; i<pos+count;i++) list.add(i);

        return list;
    }
}
