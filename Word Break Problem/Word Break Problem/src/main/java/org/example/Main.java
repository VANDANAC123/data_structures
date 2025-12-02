package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args)
    {
     List<String> str = new ArrayList<>(Arrays.asList("ram", "samuel", "winter", "man", "mango", "icecream", "and", "i", "love", "ice", "cream"));
     String check = "ilovewinterandicecream";
        wordBreak wb= new wordBreak();
        wb.wordBreaking(str,check,"");

    }
}

class wordBreak{

    public void wordBreaking(List<String> str,String wordCheck,String result){

        if(wordCheck.length()==0){
            System.out.println(result);
            return ;
        }

        for(int i=1;i<=wordCheck.length();i++){
            String substrings=wordCheck.substring(0,i);
            if(dictionaryExists(substrings,str)){
                wordBreaking(str, wordCheck.substring(i, wordCheck.length()),result + substrings + " ");
            }
        }

    }

    public boolean dictionaryExists(String substrings,List<String> str) {


            if(str.contains(substrings)){
              //  int removElement=str.indexOf(substrings);
               // str.remove(removElement);
               // System.out.println("Substring found: " + substrings);
                return true;
            }
        return false;
    }


}