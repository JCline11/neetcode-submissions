class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        HashMap<Character, Character> closeOpen = new HashMap<Character, Character>();
        closeOpen.put(')', '(');
        closeOpen.put('}', '{');
        closeOpen.put(']', '[');

        for(char c : s.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                stack.push(c);
            }
            else if (!stack.isEmpty() && stack.peek() == closeOpen.get(c)){
                stack.pop();
            }
            else {
                return false;
            }
            
        }

        return stack.isEmpty();
    }
}
