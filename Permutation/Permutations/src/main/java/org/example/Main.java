package org.example;


public class Main {
    public static void main(String[] args) {

        permutation per =new permutation();
                per.permute("ABCD", 0);

    }
}

class permutation{

    public void permute(String str,int indexes){

        if(str.length()==indexes){
            System.out.println("the permuted value is : " + str);
            return;
        }

        // ABC  ->  ABC , ACB, BAC, BCA, CAB, CBA

        for (int i=indexes;i<str.length();i++){
            str=swap(str,indexes,i);  // ABC
           // System.out.println("the first swap is :"+ str + indexes + " "+i);
            permute(str,indexes+1);
          // str=swap(str,indexes,i);
          // System.out.println("the second swap is :"+ str);
        }
    }

    public String swap (String str,int i,int j) {

        char[] temp=str.toCharArray();
        char swapvalue=temp[i]; // A
        temp[i]=temp[j]; // A
        temp[j]=swapvalue; // A

        return new String(temp);

    }


}

