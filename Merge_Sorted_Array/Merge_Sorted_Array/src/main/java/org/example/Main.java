package org.example;

public class Main {
    public static void main(String[] args) {
        // merge sorted array
        int[] num1 = {16, 7, 3, 1};
        mergesort(num1,0,num1.length);

    }

        public static void mergesort(int[] num1, int l, int end){
        int m;
        if(l<end){
            m=l+(end-l)/2; //   m=2, m=1

            mergesort(num1,l,m); // 16,7    l,end= 0,2
            mergesort(num1,m+1,end); // 3,1



        }






    }

}

