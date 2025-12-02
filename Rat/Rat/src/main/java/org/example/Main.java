package org.example;

import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    public static void main(String[] args)
    {
       int[][] maze= {
               {1, 0, 0, 0, 0},
               {1, 1, 0, 1, 0},
               {0, 1, 1, 0, 0},
               {0, 0, 1, 1, 0},
               {1, 1, 1, 1, 1}
        };

       solveRat rat =new solveRat();
         int[][] result = rat.ratPath(maze);
         for (int i=0;i<result.length;i++){
             for (int j=0;j<result[0].length;j++){
                 System.out.print(result[i][j]);
             }
             System.out.println("");
         }
    }
}

class solveRat {

    public int[][] ratPath(int[][] maze) {

        int row = maze.length;
        int col = maze[0].length;


        Cell[][] result = new Cell[row][col];
        int[][] path = new int[row][col];

        if(maze[row-1][col-1]==1) {
            path[row - 1][col - 1] = 1;
        }// Mark the destination cell

        boolean[][] visited = new boolean[row][col];

        int[] rowDir = {-1, 1, 0, 0}; // right, down, left, up
        int[] colDir = {0, 0, -1, 1}; // right, down, left, up
        visited[0][0] = true; // Start from the top-left corner
        result[0][0] = null; // Start point

        Queue<Cell> queue = new ArrayDeque<>();

        queue.add(new Cell(0, 0));
        while (!queue.isEmpty()) {
            Cell current = queue.poll();
            for (int i = 0; i < 4; i++) {
                int dx = current.x + rowDir[i];
                int dy = current.y + colDir[i];
                if (dx >= 0 && dy >= 0 && dx < row && dy < col && !visited[dx][dy] && maze[dx][dy] == 1) {
                    visited[dx][dy] = true;
                    result[dx][dy] = current;
                    queue.add(new Cell(dx, dy));
                }
            }
        }

        // Backtrack to find the path
        for (Cell cell = result[row - 1][col - 1]; cell != null; cell = result[cell.x][cell.y]) {
            path[cell.x][cell.y] = 1; // Mark the path
            System.out.println("Cell: (" + cell.x + ", " + cell.y + ")");
        }
        return path;
    }
}

class Cell{
    int x;
    int y;
    Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }
}