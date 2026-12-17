class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, Set<Character>> rowCheck = new HashMap<>();
        HashMap<Integer, Set<Character>> columnCheck = new HashMap<>();
        HashMap<String, Set<Character>> boxCheck = new HashMap<>();
        
        for (int r = 0; r < 9; r++){
            for (int c = 0; c < 9; c++){
                if (board[r][c] == '.'){
                    continue;
                }

                String squareKey = (r / 3) + "," + (c / 3);

                if (rowCheck.computeIfAbsent(r, k -> new HashSet<>()).contains(board[r][c]) ||
                    columnCheck.computeIfAbsent(c, k -> new HashSet<>()).contains(board[r][c]) ||
                    boxCheck.computeIfAbsent(squareKey, k -> new HashSet<>()).contains(board[r][c])) {
                    return false;
                }

                rowCheck.get(r).add(board[r][c]);
                columnCheck.get(c).add(board[r][c]);
                boxCheck.get(squareKey).add(board[r][c]);
            }
        }
        return true;
    }
}
