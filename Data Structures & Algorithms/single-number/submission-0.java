class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> set = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            set.put(nums[i], set.getOrDefault(nums[i], 0) + 1);
        }

        for(Integer val : set.keySet()){
            if (set.get(val) == 1){
                return val;
            }
        }

        return 0;
    }
}
