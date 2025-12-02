package org.example;

import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

    public static void main(String[] args) {

        int[][] mase=
                {
                        { 1, 0, 1, 0, 0, 0, 1, 1, 1, 1 },
                        { 0, 0, 1, 0, 1, 0, 1, 0, 0, 0 },
                        { 1, 1, 1, 1, 0, 0, 1, 0, 0, 0 },
                        { 1, 0, 0, 1, 0, 1, 0, 0, 0, 0 },
                        { 1, 1, 1, 1, 0, 0, 0, 1, 1, 1 },
                        { 0, 1, 0, 1, 0, 0, 1, 1, 1, 1 },
                        { 0, 0, 0, 0, 0, 1, 1, 1, 0, 0 },
                        { 0, 0, 0, 1, 0, 0, 1, 1, 1, 0 },
                        { 1, 0, 1, 0, 1, 0, 0, 1, 0, 0 },
                        { 1, 1, 1, 1, 0, 0, 0, 1, 1, 1 }
                };

        numberOfIslands sp=new numberOfIslands();
        int value= sp.getcountIslands(mase);
        System.out.println(value);


    }
}

class numberOfIslands {

    //shortest path based on the source and destaination
    static int kRow[]={-1,1,0,0,-1,1,-1,1};
    static int kColumn[] ={0,0,-1,1,1,1,-1,-1};

    public void recursiveIslands(int[][] mase,boolean[][] visited,int row,int column,int i,int j) {

        Queue<Cell> queue1=new ArrayDeque<>();
        queue1.add(new Cell(i, j));

        visited[i][j] = true;

        while(!queue1.isEmpty()){
            Cell current=queue1.poll();
            for(int h=0;h<8;h++) {
                int dx = current.x + kRow[h];
                int dy = current.y + kColumn[h];
                if (dx >= 0 && dy >= 0 && dx<row && dy<column && !visited[dx][dy] && (mase[dx][dy] == 1)) {
                    visited[dx][dy]=true;
                    queue1.add(new Cell(dx, dy));
                }
            }

        }

    }
    public int getcountIslands(int[][] mase){

        int island=0;

        int row=mase.length;
        int column=mase[0].length;
        boolean visited[][]= new boolean[row][column];

        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                if(mase[i][j]==1 && !visited[i][j]){
                    recursiveIslands(mase,visited,row,column,i,j);
                    island++;
                }
            }
        }
        return island;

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