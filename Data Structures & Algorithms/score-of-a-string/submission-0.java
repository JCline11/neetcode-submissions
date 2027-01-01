class Solution {
    public int scoreOfString(String s) {
        int val = 1;
        int len = s.length();
        int sum = 0;
        while (val < len){
            sum += Math.abs(s.charAt(val - 1) - s.charAt(val));
            val++;
        }
        return sum;
    }
}