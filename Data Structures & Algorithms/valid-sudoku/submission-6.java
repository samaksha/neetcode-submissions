class Solution {
    public boolean isValidSudoku(char[][] board) {
        int row= 9;
        int col = 9;
        System.out.println("row");

        for(int i = 0 ; i < row ; i++) {
            HashSet<Character> set = new HashSet<>();
            for(int j = 0; j < col ; j++) {
                if(set.contains(board[i][j])) return false;
                if(board[i][j] != '.') set.add(board[i][j]);
            }
        }

        System.out.println("col");

        for(int i = 0; i < row ; i++) {
            HashSet<Character> set = new HashSet<>();
            for(int j = 0; j < col; j++) { 
                if(set.contains(board[j][i])) return false;
                if(board[j][i] != '.') set.add(board[j][i]);
            }
        }
        System.out.println("box");


        for(int i = 0; i < row; i = i + 3) {
            for(int j = 0; j < col; j = j + 3) {
                HashSet<Character> set = new HashSet<>();

                for(int r = i; r < (i + 3); r++) {
                    for(int c = j; c < (j + 3); c++) {
                        if(set.contains(board[r][c])) return false;
                        if(board[r][c] != '.') set.add(board[r][c]);
                    }
                }

            }
        }

        return true;


    }
}
