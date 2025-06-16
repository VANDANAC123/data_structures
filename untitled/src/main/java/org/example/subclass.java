package org.example;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class  subclass
{
    Integer b=23;
    static Integer a=10;

    static {
        System.out.println("The staitc block");
    }
    public static void display() {
        System.out.println("the value of a issss " + a );

    }
    public  void display2() {
        System.out.println("the value of a issss " + Integer.sum(a , b) );

    }


    /*List<Integer> list= new ArrayList<>();

    List<Integer> list3= new ArrayList<>();
    List<Integer> list5= new ArrayList<>();

    Integer[] list2 ={-12, 8, -7, 6, 16, -9, 14};
    Integer[] list4 ={ 8,  6, 16, 14};
    list3= Arrays.stream(list2).filter(x->x>0).collect(Collectors.toList());// 8,6,12,14
    //descending order of list
    list5= Stream.of(list4).sorted(Collections.reverseOrder()).toList();
    // to get positive values and find avrg of it
    var length=list3.size();
    list3=list3.stream().sorted().toList();

        System.out.println(list3);
        System.out.println(list5);

    //  list3= Arrays.stream(list2).filter(x->x>0).collect(Collectors.toList());// 8,6,12,14

    Iterator<Integer> it= list3.iterator();
    Integer sum=0;

         while(it.hasNext()){
    sum=sum+it.next();
}

        System.out.println(sum/length);

        list.add(1); // index 0
        list.add(2);//1
        list.add(3);//2
        list.add(4);//index 3

    // System.out.println(list.get(3));

    // insert element at index 2
        list.set(2,10);
    //list.set()
        System.out.println(list.get(2));
        System.out.println(list);
        System.out.println(list3);*/

}
