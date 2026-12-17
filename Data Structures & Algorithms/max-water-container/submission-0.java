class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int begin = 0;
        int end = heights.length -1;

        while (begin < end){
            int base = end - begin;
            int height = (heights[begin] < heights[end]) ? heights[begin] : heights[end];
            int area = base * height;
            System.out.println(area);
            if (area > max){
                max = area;
            }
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
