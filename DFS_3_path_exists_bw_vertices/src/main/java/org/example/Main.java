package org.example;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        pathExits pe=new pathExits();
        pe.addEdge(0,3);
        pe.addEdge(1,0);
        pe.addEdge(1, 2);
        pe.addEdge(1, 4);
        pe.addEdge(2, 7);
        pe.addEdge(3, 4);
        pe.addEdge(3, 5);
        pe.addEdge(4, 3);
        pe.addEdge(4, 6);
        pe.addEdge(5, 6);
        pe.addEdge(6, 7);
        boolean[] visited = new boolean[8];
        pe.bfs(0,7,visited);

    }
}

class pathExits{
    // path exists b/w vertices in unidirectional way
    int source;
    int destination;

    HashMap<Integer,LinkedList<Integer>> graph= new HashMap<>();


    public void vertices(int v){
        graph.put(v,new LinkedList<>());

    }
    public void addEdge(int s,int d){
        if(!graph.containsKey(s)){
            vertices(s);
        }
            graph.get(s).add(d);
    }

    public boolean bfs(int start ,int end,boolean[] visited) {

        visited[start] = true;
        System.out.print(start + " ->");
            if (start == end) {
                return true;
            }
            for (Integer j : graph.get(start)) {
                if (!visited[j] ) {
                    bfs(j, end,visited);
                    return true;
                }
            }
        return false;
    }
}
