package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args)

    {
        System.out.println("Hello world!");
    }
}

 class minDistance {

     HashMap<Integer, LinkedList<int[]>> graph = new HashMap<>();

     public void calDistance(int src1, int src2, int target) {

                 if(graph.containsKey(src1)){
                  LinkedList<int[]> values= graph.get(src1);
         }

     }

     private void recursive(LinkedList<int[]> values, int src2) {

         Queue<Integer>   queue1 = new ArrayDeque<>();
         queue1.add(0);
         if(!queue1.isEmpty()) {
             for (int[] graph : values) {
                 int a = graph[0];
                 int w = graph[1];
             }
         }
     }



     public void addVertexes(int v) {
         graph.put(v, new LinkedList<int[]>());
     }

     public void addEdges(int s, int d, int w) {
         if (!graph.containsKey(s)) {
             addVertexes(s);
         }
         graph.get(s).add(new int[]{d, w});
     }

 }


class edge {
    int vertex;


    public void edge(){


    }
}