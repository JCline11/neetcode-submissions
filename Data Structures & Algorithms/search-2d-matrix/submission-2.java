class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        for(int i = 0; i < m; i++){
            if(target <= matrix[i][n-1]){
                int row = i;
                int index = Arrays.binarySearch(matrix[row], target);
                if (index >= 0){
                    return true;
                }
            }
        }

        return false;
    }
}
