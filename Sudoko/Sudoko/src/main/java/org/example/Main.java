package org.example;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // to find the duplicates character in 3*3 set

        char[][] mase= {
                {'5','3','.','.','7','.','.','.','.'},
                {'m','6','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','6','.','.'},
                {'8','.','.','6','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'l','.','.','4','1','9','.','5','5'},
                {'7','.','.','.','8','.','.','7','9'}
        };

        solveSudoko sudoko = new solveSudoko();
        boolean result=sudoko.solveSudoku(mase,0,0,3,3);
        System.out.println("result value is :"+ result);
    }

}

class solveSudoko {


    public boolean solveSudoku(char[][] board, int startRow,int endColumn,int sub_Row,int sub_Column) {
        if (board == null || board.length == 0) {
            return false;
        }

        int rows= board.length;
        int columns=board[0].length;

        if (startRow >= rows) {
            return false; // Out of bounds
        }
        Map<Character, Character> map = new HashMap<>();
        for(int i=0 ;i<sub_Row;i++){
           int startRow1=i+startRow;
            for(int j=endColumn;j<sub_Column;j++) {
                if ((map.containsValue(board[startRow1][j])) && (board[startRow1][j] != '.')) {
                    System.out.println("value of sudoko which has duplicate is : "+ board[startRow1][j]);
                    return true;
                } else{
                    map.put(board[startRow1][j], board[startRow1][j]);
                }
            }
        }
        if(endColumn<columns && startRow<rows && sub_Column<columns ) {
            return solveSudoku(board, startRow, endColumn+3, sub_Row, sub_Column+3);
        }
        else if(sub_Column>=columns && startRow<rows && sub_Row<rows) {
            return solveSudoku(board, startRow + 3, 0, 3, 3);
        }
        return false;
    }

}