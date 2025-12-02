package org.example;

import java.util.Arrays;

public class Main {
    public static void main(String[] args)
    {
        int[] arr1 = {1, 4, 8, 10};
        int[] arr2 = {2,3,9};
        merge2arrays(arr1,arr2);
    }

    public static void merge2arrays(int[] arr1, int[] arr2){

        int[] result= new int[arr1.length + arr2.length];

        int l=0;
        int r= 0;
        int index=0;

        while(l< (arr1.length) && r< (arr2.length)){

            if(arr1[l]>arr2[r]){
              result[index]=arr2[r];
              index++;
              r++;
            }
            else if(arr1[l]<arr2[r]){
                result[index]=arr1[l];
                index++;
                l++;
            }else if(arr1[l]==arr2[r]){
                result[index]=arr1[l];
                index++;
                l++;
            }
        }

        while(l<(arr1.length)){
            result[index]=arr1[l];
            index++;
            l++;
        }
        while(r<(arr2.length)){
            result[index]=arr2[r];
            index++;
            r++;
        }

          l=0 ;r=0;
        for(int i=0;i<result.length;i++){
            if(i<arr1.length){
                arr1[l]=result[i];
                l++;
            }
            else{
                arr2[r]=result[i];
                r++;
            }
        }
        for(int i=0;i<arr1.length;i++){
            System.out.println(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            System.out.println(arr2[i]);
        }

    }
}