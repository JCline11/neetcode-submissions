class Solution {
    public int[] plusOne(int[] digits) {
        int carry = 1;
        Vector<Integer> dig = new Vector<>();
        for (int i = digits.length -1; i >= 0; i--){
            int num = digits[i] + carry;
            if (num == 10){
                dig.add(0);
                carry = 1;
                if (i == 0){
                    dig.add(1);
                }
            }
            else {
                dig.add(num);
                carry = 0;
            }
        }

        int[] res = new int[dig.size()];

        int index = 0;
        for(int i = dig.size()-1; i >= 0; i--){
            res[index] = dig.get(i);
            index ++;
        }

        return res;
    }
}
