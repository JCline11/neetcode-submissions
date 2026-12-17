class Solution {
    public boolean isHappy(int n) {        
        int res = n;
        Set<Integer> set = new HashSet<>();

        while (res != 1){
            String str = String.valueOf(res);
            res = 0;
            for(int i = 0; i < str.length(); i++){
                int ind = Integer.parseInt(String.valueOf(str.charAt(i)));
                res += ind * ind;
                System.out.print(ind);
            }
            
            if (set.contains(res)){
                return false;
            }

            set.add(res);
        }

        return true;
    }
}
