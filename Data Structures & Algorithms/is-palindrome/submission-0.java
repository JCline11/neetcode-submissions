class Solution {
    public boolean isPalindrome(String s) {       
        String str = s.toLowerCase().replaceAll("[^a-zA-Z0-9]","");
        int end = str.length()-1;

        for(int i = 0; i < end; i++ ){
            if(str.charAt(i) != str.charAt(end)){
                return false;
            }
            end--;
        }
        return true;
    }
}
