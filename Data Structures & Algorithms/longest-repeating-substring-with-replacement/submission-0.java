class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> table = new HashMap<>();
        int res = 0;

        int l = 0, maxf = 0;

        for (int i = 0; i < s.length(); i++){
            
            table.put(s.charAt(i), table.getOrDefault(s.charAt(i), 0)+1);

            maxf = Math.max(maxf, table.get(s.charAt(i)));

            while((i - l + 1) - maxf > k) {
                table.put(s.charAt(l), table.get(s.charAt(l)) - 1);
                l++;
            }
            res = Math.max(res, i-l + 1);
        }

        return res;
    }
}
