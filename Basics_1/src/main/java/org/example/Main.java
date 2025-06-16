package org.example;

import java.awt.*;
import java.util.*;

public class Main {

    static LinkedListClass head;

    public static void main(String[] args) throws AWTException, InterruptedException {


        /*graph_implementaion g=new graph_implementaion();
        g.addVertex(5);
        g.addEdges(0, 1, true);
        g.addEdges(0, 4, true);
        g.addEdges(1, 2, true);
        g.addEdges(1, 3, true);
        g.addEdges(1, 4, true);
        g.addEdges(2, 3, true);
        g.addEdges(3, 4, true);
        g.bfs(0);*/

        /*char[][] mat =
                {
                        {'O', 'M', 'O', 'O', 'X'},
                        {'O', 'X', 'X', 'O', 'M'},
                        {'O', 'O', 'O', 'O', 'O'},
                        {'O', 'X', 'X', 'X', 'O'},
                        {'O', 'O', 'M', 'O', 'O'},
                        {'O', 'X', 'X', 'M', 'O'}
                };

        maze m=new maze();
        int[][] value=m.bfs(mat);

        for (var r: value) {
            System.out.println(Arrays.toString(r));
        }*/

        Robot robot = new Robot();
        Random random = new Random();
        for (int i = 0;i <= 900;i++){
           // robot.mousePress(InputEvent.BUTTON1_MASK);
           robot.mouseMove(random.nextInt(400), random.nextInt(400));
            //  System.out.println("hello"+System.currentTimeMillis());
            System.out.println("hello dear");
            System.out.println(i);
            Thread.sleep(6000);
        }

    }


    public static void addElements(int data) {

        LinkedListClass node1 = new LinkedListClass(data);
        if (head == null) {
            head = node1;
        } else {
            LinkedListClass node2 = head;
            while (node2.next != null) {
                node2 = node2.next;
            }
            node2.next = node1;
        }
    }

    public static void insertAtBeginning(int data) {

        LinkedListClass node1 = new LinkedListClass(data);

        //    3 50 1 100 2 null head =50
        node1.next = head;
        head = node1;

    }

    public static void displayvalues() {

        LinkedListClass node1 = head;
        while (node1 != null) {
            System.out.print(node1.value + "-->");
            node1 = node1.next;
        }
        System.out.print("null");
    }

    public static void insertAtPosition(int data, int index) {
        LinkedListClass newnode = new LinkedListClass(data);
        LinkedListClass node1 = head;
        for (int i = 0; i < index - 1; i++) {
            //  1 200 3 null   ---->  1 100 2 200 3 null
            newnode.next = node1.next;
            node1.next = newnode;
        }
    }

    public static void deleteByValue(int data){

        LinkedListClass node1 = head;

        if(head.value==data){//    1 100 2 200 3 null ------> 1 200 3 null
            head=head.next;
            return;
        }
        while((node1.next!=null) && (node1.next.value!=data)) {
            //  System.out.println("while loop value" +node1.value);
            node1 = node1.next;
        }
        if(node1!=null && node1.next==null && (node1.value==data)){
            node1.next=null;
            // System.out.println("inside");
            return;
        }
        node1.next=node1.next.next;

    }

}
class graph_implementaion{

    LinkedList<Integer> adj[];
    public void addVertex(int v) {
        adj=new LinkedList[v];
        for(int i=0;i<v ;i++){
            adj[i]=new LinkedList<Integer>();
        }
    }

    public void addEdges(int s, int d, Boolean value){

        adj[s].add(d);
        adj[d].add(s);
        System.out.println(adj[d]);
        System.out.println(adj[s]);
    }

    public void bfs(int starttraverse ){
        Boolean visited_value[]= new Boolean[adj.length];
        for(int i=0;i<adj.length;i++){
            visited_value[i]=false;
        }
        Integer parent_value[]= new Integer[adj.length];
        Queue<Integer> que=new LinkedList<>();
        que.add(starttraverse);
        visited_value[starttraverse]=true;
        parent_value[starttraverse]=-1;
        while(!que.isEmpty()){
            int p=que.poll();
            System.out.println(p);
            for(int nextvalue : adj[p]){
                if(visited_value[nextvalue]!=true) {
                    visited_value[nextvalue] = true;
                    que.add(nextvalue);
                    parent_value[nextvalue]=nextvalue;

                }
            }
        }
    }

}


class mainlogic{

    //  testthread t=new testthread();

        /*Thread thread1=new Thread(new Runnable()
        {
            @Override
            public void run() {
                for(int i=0;i<1000;i++){
                    t.test();
                }
            }
        }
        );
        Thread thread2=new Thread(new Runnable()
        {
            @Override
            public void run() {
                for(int i=0;i<1000;i++){
                    t.test();
                }
            }
        }
        );*/

        /*Runnable thread1=() ->{
                for (int i = 0; i < 100000; i++) {
                    t.test();
                }

        };
        Runnable thread2=() ->{
                for(int i=0;i<10000;i++){
                    t.test();
                }
        };
        //thread1.start();

      //  thread2.start();
      //  thread1.join();
       // thread2.join();
        thread1.run();
        thread2.run();

        System.out.println("count value is - "+ t.count);*/



        /*LinkedList<Integer> list1=new LinkedList<Integer>();
        LinkedList<Integer> list2=new LinkedList<Integer>();
        LinkedList<Integer> list3=new LinkedList<Integer>();
        ;

        list1.add(10);
        list1.add(2);
        list1.add(3);
        list2.add(4);
        list2.add(5);
        list2.add(6);


        for (int i=0;i< list1.size();i++){
            System.out.println("value"+list1.get(i));
            System.out.println("value"+list2.get(i));
            int sum=list1.get(i)+list2.get(i);
            System.out.println("sum"+sum);
            list3.add(sum);
           // System.out.println("l3 list "+list3);

        }
        System.out.println(list3);
*/



    // node creation logics
       /* addElements(1);
        addElements(2);
        addElements(3);
        addElements(4);
        // insertAtBeginning(50);
        displayvalues();
        deleteByValue(2);
        displayvalues();*/


        /*Robot robot = new Robot();
        Random random = new Random();
        for (int i = 0;i <= 900;i++){
           // robot.mousePress(InputEvent.BUTTON1_MASK);
           robot.mouseMove(random.nextInt(400), random.nextInt(400));
            //  System.out.println("hello"+System.currentTimeMillis());
            System.out.println("hello dear");
            System.out.println(i);
            Thread.sleep(6000);
        }*/

    // add 2 nodes (sum)

}
class maze{

    public int[][] bfs(char[][] mase){

        int row=mase.length;
        int columns=mase[0].length;

        int result[][] = new int[row][columns];
        Boolean visibility[][]=new Boolean[row][columns];

        Queue<cell> queue= new ArrayDeque<>();

        for(int i=0;i<row ;i++){

            for(int j=0;j<columns;j++){

                if(mase[i][j]=='M'){
                    queue.add(new cell(i,j,0));
                    result[i][j]=0;


                }
                else if(mase[i][j]=='X'){
                    result[i][j] = -1;
                }
                visibility[i][j]=false;
            }
        }

        int rows[]= {-1,1, 0, 0};
        int columnsss[]={0,0,-1,1};

        while(!queue.isEmpty()){
            cell current=  queue.poll();

            for( int i=0;i<rows.length;i++ ){
                int x=current.x+rows[i];
                int y=current.y+columnsss[i];
                if( (x>=0) && (y>=0)  && (x<row) && (y<columns) && (mase[x][y]=='O') && (!visibility[x][y])) {
                    result[x][y] = current.distance + 1;
                    visibility[x][y] = true;
                    queue.add(new cell(x, y, current.distance + 1));
                }
            }
        }

        return result;
    }


}

class cell{
    int x;
    int y;
    int distance;

    cell(int x,int y,int distance){
        this.x=x;
        this.y=y;
        this.distance=distance;

    }

}