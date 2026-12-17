class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<HashMap<Character, Integer>, List<String>> map = new HashMap<>();

        for (String s : strs){
            HashMap <Character, Integer> strMap = new HashMap<>();
            for(int i = 0; i < s.length(); i++){
                strMap.put(s.charAt(i), strMap.getOrDefault(s.charAt(i), 0) + 1);
            }
            if (!map.containsKey(strMap)){
                map.put(strMap, new ArrayList<String>(Arrays.asList(s)));
            }
            else{
                map.get(strMap).add(s);
            }
        }
        List<List<String>> res = new ArrayList<List<String>>();

        for(List<String> r : map.values()){
            res.add(r);
        }
        return res;
    }
}
