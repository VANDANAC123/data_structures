package org.example;

public class Main {
    public static void main(String[] args) {
        char[][] mase = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '6', '.', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        solveSudoko sudoko = new solveSudoko();
        char[][]  resultedBoard= sudoko.Sudok(mase);
        for (int i = 0; i < resultedBoard.length; i++) {
            for (int j = 0; j < resultedBoard[0].length; j++) {
                System.out.print(resultedBoard[i][j] + " ");
            }
        }
    }

}

 class solveSudoko{
        public  char[][]  Sudok(char[][] board) {

            int rows = board.length;
            int columns = board[0].length;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    if (board[i][j] == '.') {
                        for (char c = '1'; c <= '9'; c++) {
                            exists(board, i, j, c);
                        }
                    }

                }
            }
            return board;
        }

    public boolean exists(char[][] board, int i, int j, char c) {

        // Check if the character c already exists in the same row, column, or 3x3 subgrid
        for (int x = 0; x < board.length; x++) {
            if (board[i][x] == c || board[x][j] == c) {
                return false; // Character exists in the same row or column
            }
        }

        int subRowStart = (i / 3) * 3;
        int subColStart = (j / 3) * 3;

        for (int x = subRowStart; x < subRowStart + 3; x++) {
            for (int y = subColStart; y < subColStart + 3; y++) {
                if (board[x][y] == c) {
                    return false; // Character exists in the same 3x3 subgrid
                }
            }
        }

        // If character does not exist, you can place it in the board
        board[i][j] = c;
         return true;

    }


}

