class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int dif = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < numbers.length; i++){
            dif = target - numbers[i];
            if(map.containsKey(dif)){
                return new int[]{map.get(dif), i+1};
            }
            map.put(numbers[i], i+1);
        }
        return new int[]{0,0};
    }
}
