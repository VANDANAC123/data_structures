package org.example;

public class Main {

    public static void main(String[] args) {
        int arr[] =  {3, 5, 8, 15, 19};
        int x = 9;
        int result = checkLowerBound(arr, x);
        System.out.println("result of lower bound is " + result);
        int result2 = checkHigherBound(arr, x);
        System.out.println("result of higher bound is " + result2);
    }


    public static int checkLowerBound(int[] arr, int x) {

        int result = 0;
        for (int i = 1; i < arr.length-1; i++) {
            if (arr[i] >=x) {
                result = (i-1);
                return result;
            }
        }
        return result;
    }
    public static int checkHigherBound(int[] arr, int x) {

        int result = 0;
        for (int i = 1; i < arr.length-1; i++) {
            if (arr[i] > x) {
                result = (i);
                return result;
            }
        }
        return result;
    }


}