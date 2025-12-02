package org.example;

import java.util.ArrayList;

public class Main {

    static int[] nums={1,2,3}; // 1,12,123,2,23,3,,13


    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> result= new ArrayList<>();
        ArrayList<Integer> path= new ArrayList<>();
       result= recursivemethod( nums ,path,0,result);

    }

    private static ArrayList<ArrayList<Integer>> recursivemethod(int[] nums, ArrayList<Integer> path,int start,ArrayList<ArrayList<Integer>> result) {
        result.add(new ArrayList<>(path));
        System.out.println("Start value before loop: " + start);
        for(int i=start;i<nums.length;i++){
        path.add(nums[i]);
        recursivemethod(nums,path,i+1,result);
        path.remove(path.size()-1);
       // recursivemethod(nums,path,i+1,result);
        }

return result;
    }


    /*public static void subsets(int[] nums,ArrayList<Integer> path,ArrayList<ArrayList<Integer>> result){

        for(int i=0;i<nums.length;i++){
            recursive(nums,i,path,result);
        }
    }
*/

    /*public static void recursive(int[] nums,int start,ArrayList<Integer> path, ArrayList<ArrayList<Integer>> result){

        for(int i=start;i<nums.length;i++){
            path.add(nums[i]);
            result.add(new ArrayList<>(path));
        }

    }*/

}