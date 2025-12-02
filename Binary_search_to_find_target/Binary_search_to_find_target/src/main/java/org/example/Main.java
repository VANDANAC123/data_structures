package org.example;

public class Main {

    public static void main (String[] args) {

        int[] array = {3, 4, 5, 5, 6, 12, 16, 17,18};
        int target = 6;
        int mid = array.length / 2; // 4

        int result=testBinarySearch(array,mid,target);
        System.out.println("result is "+result);

    }

    private static int testBinarySearch(int[] array, int mid, int target) {
          int result=0;
        if(array[mid]==target){
            result=mid;
            System.out.println("inside the equal target");
            return result;
        }
        else if (array[mid]>target){
            while(mid>0){
                if(array[mid]!=target){
                    mid--;
                }
                else {
                    result=mid;
                    System.out.println("inside the less than middle ");
                    return result;
                }
            }
        }
        else if(array[mid]< target){
            while(mid>array.length){
                if(array[mid]!=target){
                    mid++;
                }
                else {
                    result=mid;
                    System.out.println("inside the greater than middle ");
                    return result;
                }
            }
        }
        return result;

    }
}
