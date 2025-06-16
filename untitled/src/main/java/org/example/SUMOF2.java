package org.example;

import java.util.ArrayList;

public class  SUMOF2 {

    // Check if a pair with given sum exists in sorted ArrayList.
    // get all the pairs whose sum is equal to target

    public static ArrayList<ArrayList<Integer>> checkSumOf(int target, ArrayList<Integer> list1) {

        ArrayList<ArrayList<Integer>> list3 = new ArrayList<>();


        for (int i = 0; i < list1.size(); i++) {
            for (int j = i + 1; j < list1.size(); j++) {
                if ((list1.get(i) + list1.get(j)) == target) {
                    ArrayList<Integer> list4 = new ArrayList<>();
                    list4.add(list1.get(i));
                    list4.add(list1.get(j));
                    list3.add(list4);


                }

            }
        }
        return list3;
    }

    // get all the pairs whose sum is equal to target
        /*int target = 5;
         ArrayList<ArrayList<Integer>> list3 = new ArrayList<>();
        SUMOF2 obj =new SUMOF2();
        list3=obj.checkSumOf(target, list1);
        System.out.println(list3);*/


}
