class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int begin = 0;
        int end = heights.length -1;

        while (begin < end){
            int area = Math.min(heights[begin], heights[end]) * (end-begin);
            max = Math.max(area, max);
            if(heights[begin] < heights[end]){
                begin++;
            }
            else {
                end--;
            }
        }
        return max;
    }
}
