package org.example;

public class Main {
    public static void main(String[] args)
    {
        knight k = new knight();
        int[][] result=k.knightSort();
        for(int i=0;i<result.length;i++){
            for(int j=0;j<result[i].length;j++){
                System.out.print(result[i][j] + "  ");
            }
            System.out.println();
        }

    }
}

class knight{

    public int[][] knightSort(){

        int[][] result= new int[8][8];
        boolean visited[][] = new boolean[8][8];
        int move=0;

        int row =8;
        int col=8;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                int count=move;
                move=recursiveKnight(i,j,result,count,visited);

            }
        }
        return result;


    }

    public int recursiveKnight(int x,int y,int[][] result,int move,boolean[][] visited){


        int[] dRow={  2, 1, -1, -2, -2, -1,  1,  2 };
        int[] dCol={  1, 2,  2,  1, -1, -2, -2, -1 };

        if(move==8*8){
            return move;
        }


        for(int i=0;i<8;i++){
            int newX = x + dRow[i];
            int newY = y + dCol[i];
            if(newX >= 0 && newX < 8 && newY >= 0 && newY < 8 && !visited[newX][newY]) {
                visited[newX][newY] = true;
                x=newX;
                y=newY;
                move++;
                result[newX][newY] = move;
                recursiveKnight(newX, newY, result, move, visited);
            }

        }


return move;
    }



}