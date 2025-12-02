package org.example;

import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    public static void main(String[] args)

    {
        char[][] mat = {
                "YYYGGGGGGG".toCharArray(),
                "YYYYYYGXXX".toCharArray(),
                "GGGGGGGXXX".toCharArray(),
                "WWWWWGGGGX".toCharArray(),
                "WRRRRRGXXX".toCharArray(),
                "WWWRRGGXXX".toCharArray(),
                "WBWRRRRRRX".toCharArray(),
                "WBBBBRRXXX".toCharArray(),
                "WBBXBBBBXX".toCharArray(),
                "WBBXXXXXXX".toCharArray()
        };

        flood_fill ff =new flood_fill();
        char[][] result=ff.bfs(mat,3,9,'C');
        for(int i=0;i<result.length;i++){
            for(int j=0;i<result[0].length;i++){
                System.out.print(result[i][j]);
            }
            System.out.println(" ");

        }


    }
}

class flood_fill{

    public char[][] bfs(char[][] mat,int start, int end,char target){

        int row=mat.length;
        int column =mat[0].length;

        char[][] result= new char[row][column];

        Queue<Cell> q1= new ArrayDeque<>();
        q1.add(new Cell(start,end));

        int rows[] = { -1, -1, -1, 0, 0, 1, 1, 1 };
        int columns[] = { -1, 0, 1, -1, 1, -1, 0, 1 };
        boolean visited[][] =new boolean[row][column];
        if(mat[start][end]=='X'){
            result[start][end]=target;
            visited[start][end]=true;

        }
        while(!q1.isEmpty()) {
            Cell current=q1.poll();
            for (int i = 0; i < rows.length; i++) {
                int dx = current.x+rows[i];
                int dy = current.y+columns[i];
                if(dx>=0 && dy>=0 && dx<row && dy<column && mat[dx][dy] =='X' && !visited[dx][dy]){
                    result[dx][dy]=target;
                    visited[dx][dy]=true;
                    q1.add(new Cell(dx,dy));
                }
            }
        }
        return result;
    }


}

class Cell{

    int x;
    int y;
    //  int distance;

    Cell(int x, int y ){
        this.x=x;
        this.y=y;
        //   this.distance=distance;

    }


}

