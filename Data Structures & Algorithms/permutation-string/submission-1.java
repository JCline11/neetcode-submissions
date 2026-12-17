class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        for (char c :s1.toCharArray()){
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }
        int l = s2.length() - s1.length();
        for(int i = 0; i < l+1; i++){
            HashMap<Character, Integer> map2 = new HashMap<>();
            for(int k = i; k < i + s1.length(); k++){
                map2.put(s2.charAt(k), map2.getOrDefault(s2.charAt(k), 0) + 1);
            }
            if (map1.equals(map2)){
                return true;
            }
        }

        return false;
    }
}
