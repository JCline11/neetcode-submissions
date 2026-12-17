class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> list = new HashMap<>();

        for (String str : strs) {
            int[] count = new int[26];
            for (char c : str.toCharArray()){
                count[c - 'a']++;
            }

            String key = Arrays.toString(count);
            list.putIfAbsent(key, new ArrayList<>());
            list.get(key).add(str);
        }
        return new ArrayList<>(list.values());
    }
}
