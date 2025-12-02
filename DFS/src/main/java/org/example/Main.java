package org.example;

import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

    public static  void main(String[] args){

        int[][] mase= {
                { 1, 1, 1, 1, 1, 0, 0, 1, 1, 1 },
                { 0, 1, 1, 1, 1, 1, 0, 1, 0, 1 },
                { 0, 0, 1, 0, 1, 1, 1, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 1, 0, 1 },
                { 0, 0, 0, 1, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 0, 1, 1, 0 },
                { 0, 0, 0, 0, 1, 0, 0, 1, 0, 1 },
                { 0, 1, 1, 1, 1, 1, 1, 1, 0, 0 },
                { 1, 1, 1, 1, 1, 0, 0, 1, 1, 1 },
                { 0, 0, 1, 0, 0, 1, 1, 0, 0, 1 },
        };

        shortestPath sp=new shortestPath();
               int value= sp.getshortestpath(mase,0,0,7,5);
               System.out.println(value);
    }




}

class shortestPath {

    //shortest path based on the source and destaination

     int min_distance =0;
    static int kRow[]={-1,1,0,0};
    static int kColumn[] ={0,0,-1,1};
    public int getshortestpath(int[][] mase,int i,int j,int x,int y) {

        int row=mase.length;
        int column=mase[0].length;

        boolean visited[][]= new boolean[row][column];

        Queue<Cell> queue1=new ArrayDeque<>();
        visited[i][j]=true;
        queue1.add(new Cell(i,j,0));


        while(!queue1.isEmpty()){

            Cell current=queue1.poll();
            if (current.x == x && current.y == y) {
                min_distance = current.distance;
                break;
            }
            for(int h=0;h<4;h++) {
                int dx = current.x + kRow[h];
                int dy = current.y + kColumn[h];

                if (dx >= 0 && dy >= 0 && dx<row && dy<column && !visited[dx][dy] && (mase[dx][dy] == 1)) {
                  //  int diddddd=dist+1;
                  //  System.out.println("x and y axis are :"+ dx + " " + dy + "and its distance value is"+ diddddd);
                    queue1.add(new Cell(dx, dy, current.distance+1));
                }
            }

        }
        return min_distance;
    }

}

class Cell{

    int x;
    int y;
    int distance;

    Cell(int x, int y, int distance){
        this.x=x;
        this.y=y;
        this.distance=distance;

    }


}





