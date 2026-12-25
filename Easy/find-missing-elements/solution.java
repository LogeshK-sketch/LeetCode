class Solution {
    public static int FindMax(int[] nums){
        int max = 0;
        for(int i: nums){
            if (i > max) max = i;
        }
        return max;
    }

    public static int FindMin(int[] nums){
        int min =  Integer.MAX_VALUE;
        for(int i: nums){
            if (i < min) min = i;
        }
        return min;
    }

    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int i: nums){
            set.add(i);
        }

        int min = FindMin(nums);
        int max = FindMax(nums);
        for (int i = min+1; i<max; i++){
            if(!set.contains(i)) arr.add(i);
        }
        return arr;
    }
}
