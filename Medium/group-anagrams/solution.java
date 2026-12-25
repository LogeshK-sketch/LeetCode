class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String word : strs) {
            int[] freq = new int[26];

            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }

            StringBuilder key = new StringBuilder();

            for (int count : freq) {
                key.append('#').append(count);
            }

            String k = key.toString();

            map.putIfAbsent(k, new ArrayList<>());
            map.get(k).add(word);
        }

        return new ArrayList<>(map.values());
    }
}
