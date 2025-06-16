package org.example;
import java.util.*;

public class lonelynumber {


    public ArrayList<Integer> checklonely(ArrayList<Integer> list1) {

        ArrayList<Integer> result=new ArrayList<>();
        Map<Integer,Integer> map1= new HashMap<>();

        for(Integer values: list1){
            map1.put(values,map1.getOrDefault(values,0)+1);
        }

        for(Map.Entry<Integer, Integer> entryset: map1.entrySet()){

            if(entryset.getValue()==1){
                result.add(entryset.getKey());
            }

        }
        return result;

        // to get lonely numbers in main class

       /* lonelynumber obj =new lonelynumber();
        ArrayList<Integer> list3 = new ArrayList<>();
        list3=obj.checklonely( list1);
        System.out.println(list3);*/



    }
}
