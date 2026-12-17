class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> res = new ArrayList<List<Integer>>();
        for (int start = 0; start < nums.length - 2; start++) {

            // Skip duplicate starting values
            if (start > 0 && nums[start] == nums[start - 1]) {
                continue;
            }

            int i = start + 1;
            int end = nums.length - 1;

            while (i < end) {

                int sum = nums[start] + nums[i] + nums[end];

                if (sum == 0) {
                    res.add(Arrays.asList(nums[start], nums[i], nums[end]));

                    // Skip duplicates
                    while (i < end && nums[i] == nums[i + 1]) {
                        i++;
                    }

                    while (i < end && nums[end] == nums[end - 1]) {
                        end--;
                    }

                    i++;
                    end--;

                } else if (sum < 0) {
                    i++;

                } else {
                    end--;
                }
            }
        }
        return res;
        
    }
}
