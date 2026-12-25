class Solution {

    public static String sort(String s){
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();

        HashMap<String,List<String>> map = new HashMap<>();
        for (String k: strs){
            map.putIfAbsent(sort(k),new ArrayList<>());
            map.get(sort(k)).add(k);
        }

        return new ArrayList<>(map.values());
    }
}
