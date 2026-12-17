class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int zeroCount = 0;
        int prod = 1;
        for (int num : nums){
            if (num != 0){
                prod *= num;
            }
            else {
                zeroCount++;
            }
        }
        int[] res = new int[n];

        if (zeroCount > 1){
            for (int i = 0; i < n; i++){
                res[i] = 0;
            }
        }
        else if (zeroCount == 1){
            for (int i = 0; i < n; i++){
                if (nums[i] == 0){
                    res[i] = prod;
                }
                else{
                    res[i] = 0;
                }
            }
        }
        else {
            for (int i = 0; i < n; i++){
                res[i] = prod / nums[i];
            }
        }
        
        return res;
        
        
    }
}  
