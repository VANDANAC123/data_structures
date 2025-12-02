package org.example;

import javax.swing.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class main {

    public static void main(String[] args) {

        String s1 = "java is a programming language";
        Arrays.stream(s1.split(" ")).map(x -> x.charAt(0)).collect(Collectors.toList()).forEach(
                x -> System.out.print(x.charValue() + " "));

        System.out.println();
        String result2 = Arrays.stream(s1.split(" ")).map(x -> x.charAt(0)).map(x -> x.toString()).collect(Collectors.joining());
        System.out.print("concatinated result is :" + result2);

        System.out.println();

        String s2 = "Geeks for Geeks";

        String result3 = s2.chars().mapToObj(x -> (char) x).distinct().map(x -> x.toString()).collect(Collectors.joining(",", "[", "]"));
        System.out.print(" distinct characters in a given string are :" + result3);

        System.out.println();

        List<String> test_list = Arrays.asList("an", "a", "geek", "for", "g", "free");

        Map<String, Integer> result5 = test_list.stream().collect(Collectors.toMap(x -> x, x -> x.length()));

        result5.forEach((k, v) ->
                System.out.println(" k is  :" + k + " and value is " + v));

        Map<String, Character> result6 = test_list.stream().flatMap(x -> Arrays.stream(x.split(","))).collect(Collectors.toMap(x -> x, x -> x.charAt(0)));

        result6.forEach((k, v) ->
                System.out.println(" k is  :" + k + " and value is " + v));

        // Function to extract valid integers from a list of strings
        List<String> input_list = Arrays.asList("123", "45.67", "abc", "-789", "0", "42xyz", "100");

        input_list.stream().filter(x -> x.matches("\\d+")).map(x -> Integer.parseInt(x)).collect(Collectors.toList()).forEach(
                x -> System.out.println(" extract valid integers from a list of strings is " + x)
        );

        input_list.stream().flatMap(x -> Arrays.stream((x.split(",")))).filter(x -> x.chars().allMatch(Character::isDigit))
                .collect(Collectors.toList()).forEach(x ->
                        System.out.println(" extract valid integers from a list of strings is " + x)
                );


        input_list.stream().flatMap(x -> Arrays.stream((x.split(",")))).filter(x -> x.chars().allMatch(Character::isDigit))
                .collect(Collectors.toList()).forEach(x ->
                        System.out.println(" extract valid integers from a list of strings is " + x)
                );

        // through normal java code

        List<Integer> result7 = new ArrayList<>();

        for (int i = 0; i < input_list.size(); i++) {
            if (isvalid(input_list.get(i))) {
                result7.add(Integer.parseInt(input_list.get(i)));
            }
        }
        result7.forEach(x ->
                System.out.println(" extract valid integers from a list of strings through normal java is " + x));

        // find 2nd largest element in an array without sorting

        int[] array = {1, 5, 6, 4, 2};

        OptionalInt result8 = Arrays.stream(array).max();

        OptionalInt result9 = Arrays.stream(array).filter(x -> x < result8.getAsInt()).max();
        System.out.println(" find 2nd largest element in an array without sorting is " + result9.getAsInt());

        // through normal flow
        int temp = 0;
        for (int i = 0; i < array.length - 1; i++) {
            if ((array[i] < array[i + 1]) && (temp < array[i + 1])) {
                temp = array[i + 1];
            }
        }
        System.out.println(" find 1st largest element in an array without sorting in normal flow " + temp);


        // find occurance of character in a string and return true if occuranc eis even.

        String value = "vandna";

        Map<Character, Long> result10 = value.chars().mapToObj(x -> (char) x).collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        result10.entrySet().stream().filter(x -> x.getValue() % 2 == 0).forEach(x -> System.out.println(" the repeated key is " + x.getKey() + " true"));


        result10.values().stream().filter(x -> x % 2 == 0).forEach(x -> System.out.println(" the repeated key is " + x + " true"));

        boolean result11 = value.chars().mapToObj(x -> (char) x).collect(Collectors.groupingBy(x -> x, Collectors.counting())).values().stream().max(Comparator.comparingLong(x -> x)).map(x -> x % 2 == 0).get();

        System.out.println(" the true value is " + result11);
        //String decpompression logic

        String value2 = "eeeeeeeeffghh";
        StringBuilder output = new StringBuilder();

        StringBuilder result61 = decomposeString(value2, 0, output);
        System.out.println("result is " + result61);

        String ip = "192.168.0.1";

        // IPV4 address check
        String regex = "^((25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[1-9]?[0-9])\\.){3}(25[0-5]|2[0-4][0-9]|1[0-9][0-9]|[0-9]?[0-9])$";

        Predicate<String> result = s -> s.matches(regex);
        System.out.println(result.test(ip));

        String str1 = "hello world how are you";

       Map<String,Integer> mP4=Arrays.stream(str1.split(" ")).collect(Collectors.toMap(x->x,main::countVowels));

        mP4.entrySet().stream().filter(x->x.getValue()==2).collect(Collectors.toList()).forEach(
                        x->System.out.println("result is1 "+x));



    }


    public static int countVowels(String str1) {
       return ( int)  str1.chars().mapToObj(x->(char)x).filter(x -> x.equals('a') || x.equals('e') || x.equals('i') || x.equals('o') || x.equals('u')).count();
        // return  (int) str1.chars().mapToObj(x->(char)x).filter(x -> "aeiou".indexOf(x)!=-1).count();
       // System.out.println("result is 1 "+result5);


    }



    private static boolean isvalid(String input_list) {
        for(int i=0;i<input_list.length();i++){
            if(!Character.isDigit(input_list.charAt(i))){
                return false;
            }
        }
        return true;
    }


    private static StringBuilder decomposeString(String value2,int Start,StringBuilder output) {

          if(Start>=value2.length()){
              return output;
          }
        int count = 1;
        char currentChar = value2.charAt(Start);

        for(int i=Start+1;i<value2.length();i++) {
            if ((value2.charAt(i) == currentChar)) {
                count++;
            } else {
                break;
            }
        }
        output.append(count).append(currentChar);
        return decomposeString(value2,Start+count,output);
    }


}
