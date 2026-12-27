class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        int end = s.length()-1;
        int len = 0;
        while(end >= 0){
            if (s.charAt(end) != ' '){
                len++;
                end--;
            }
            else{
                return len;
            }
        }
        return len;
    }
}