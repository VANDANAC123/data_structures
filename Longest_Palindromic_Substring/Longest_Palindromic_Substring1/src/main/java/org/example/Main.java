package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        String s = "babbab";

        int right = s.length() - 1;

        List<String> re=check(s);

       Optional<String> result= re.stream().max(Comparator.comparingInt(String::length));
        System.out.println("result is "+result.get());
    }

   public static  List<String> check(String s) {

       List<String> result=new ArrayList<>();
// "babd"
       for (int i = 0; i < s.length(); i++) {
           int right = s.length() - 1;
           while ((right > i)) {
               if ((s.charAt(i) == s.charAt(right))) {
                  if( ispalindrome(s.substring(i, right+1))){
                      System.out.println(s.substring(i, right+1));
                      result.add(s.substring(i, right+1));
                  }
               }
               right--;
           }
       }
       return result;
   }

    private static boolean ispalindrome(String s) {
        int start = 0;
        int end = s.length()-1;// dccd
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
            else{
                end--;
                start++;
            }
        }
        return true;


    }

}

