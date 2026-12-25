class Solution {
    public int lengthOfLongestSubstring(String s) {
        List<Character> list = new ArrayList<>();

        int j = 0;
        int max = 0;
        while(j < s.length()){
            if(!list.contains(s.charAt(j))){
                list.add(s.charAt(j));
                max = Math.max(max, list.size());
                j++;
            }else{
                list.remove(0);
            }
        }

        return max;
    }
}
