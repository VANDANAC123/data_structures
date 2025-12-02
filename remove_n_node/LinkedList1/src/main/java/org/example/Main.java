package org.example;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        node head =new node(1);
        head.next= new node(2);
        head.next.next=new node(3);
        head.next.next.next = new node(4);
        head.next.next.next.next= new node(5);

        RemoveNode removeNode = new RemoveNode();
       node n=removeNode.removeNthNode(head ,2);
        removeNode.printList(n);


    }
}

class RemoveNode{


    public node removeNthNode(node head, int n) {

        node current=head;
        int length=0;

        while(current!=null){
            length++;
            current=current.next;
        }

        int targetLength= length-n+1; // 5-2+1=4

        current=head;
        for(int i=1;i<targetLength-1;i++){
            current=current.next;
        }
        current.next=current.next.next;

        return head;

    }

    public void printList(node head){

        while(head!=null){
            System.out.println("remaining elements in list are " +head.data);
            head=head.next;
        }
    }
}

class node{

    int data ;
    node next;

    public node() {
        this.data = 0;
        this.next = null;
    }

    public node(int data) {
        this.data = data;
        this.next = null;
    }
}