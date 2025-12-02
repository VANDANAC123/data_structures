package org.example;

public class Main {
    public static void main(String[] args)

    {
        totalPaths paths =new totalPaths();
        paths.addEdges(0, 6);
        paths.addEdges(0, 1);
        paths.addEdges(1, 6);
        paths.addEdges(1, 5);
        paths.addEdges(1, 2);
        paths.addEdges(2, 3);
        paths.addEdges(3, 4);
        paths.addEdges(5, 2);
        paths.addEdges(5, 3);
        paths.addEdges(5, 4);
        paths.addEdges(6, 5);
        paths.addEdges(7, 6);
        paths.addEdges(7, 1);

    }
}

class totalPaths{

     public void bfs(){}
    public void addEdges(int s,int d){



    }

}
