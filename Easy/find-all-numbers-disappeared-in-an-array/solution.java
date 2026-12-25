class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> arr = new HashSet<>();
        for(int i:nums){
            arr.add(i);
        }
        List<Integer> set = new ArrayList<>();
        for(int i = 1; i<=nums.length; i++){
            if (!arr.contains(i)) {
                set.add(i);
            }
        }
        return set;
    }
}
