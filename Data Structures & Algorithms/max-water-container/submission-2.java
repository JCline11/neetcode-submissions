class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int res = 0;

        while (left != right){
            int height = (heights[left] < heights[right]) ? heights[left] : heights[right];
            int width = right - left;
            int area = width * height;

            res = (area > res) ? area : res;

            if (heights[left] < heights[right]){
                left++;
            }
            else {
                right--;
            }
        }
        return res;
    }
}
