package org.example;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<intervals> list1 = new ArrayList<intervals>();

        list1.add(new intervals(1, 3));
        list1.add(new intervals(8, 10));
        list1.add(new intervals(2, 6));
        list1.add(new intervals(15, 18));
        overlapped(list1);

        List<employee> employee1 = new ArrayList<>();
        employee1.add(new employee("van", 200));
        employee1.add(new employee("rav", 100));
        employee1.add(new employee("tej", 300));

        Double avg = employee1.stream().mapToInt(x -> x.salary).average().orElse(0);
        System.out.println(avg);

        employee1.stream().filter(x -> x.salary > avg).collect(Collectors.toList()).forEach(x ->
                System.out.println(x.name));


        employee1.stream()
                .collect(Collectors.partitioningBy(x -> x.salary > employee1.stream()
                        .mapToInt(e -> e.salary)
                        .sum()))
                .get(true)
                .forEach(x -> System.out.println(x.name));


        // How to count the number of occurrences of a given word in a list of strings using Java 8?
        List<String> strings = Arrays.asList("java scala ruby", "java react spring java");
        String word = "java";

        Long counts = strings.stream().flatMap(s -> Arrays.stream(s.split(" "))).filter(s -> s.equals(word)).count();
        System.out.println(counts);
        // ends here

        //How to filter an array of strings by a given prefix using Java 8 Stream?
        List<String> strings2 = Arrays.asList("java", "scala", "javascript", "ruby", "spring", "angular");
        String prefix = "j";

        strings2.stream().filter(s -> s.startsWith(prefix)).collect(Collectors.toList()).
                forEach(x -> System.out.println("the strings starts with the j are :" + x));
        // ends here

        //Write a Java program using Stream to create a map from a list of
        // strings where the key is the string and the value is its length
        List<String> names = Arrays.asList("java", "scala", "javascript", "ruby");
        Map<String, Integer> map1 = names.stream().collect(Collectors.toMap(s -> s, String::length));

        for (Map.Entry<String, Integer> map2 : map1.entrySet()) {
            System.out.println("key is :" + map2.getKey() + " and value is " + map2.getValue());
        }
        // ends here

        // How to find the maximum value in a list of integers using Stream & Method Refrerence?
        List<Integer> numbers = Arrays.asList(12, 42, 36, 54, 35);
        Optional<Integer> result = numbers.stream().max((a, b) -> Integer.compare(a, b));
        //0r  Optional<Integer> result=numbers.stream().max((a, b)-> Integer::compare);
        System.out.println("the max value is :" + result.orElse(0));
        // ends here

        // How to remove all duplicates from an array of integers in Java using Java 8?
        Integer[] array = {5, 10, 3, 7, 2, 10, 5};

        Arrays.stream(array).distinct().forEach(it -> System.out.println(it));
        // ends here

        // to find the frequency of occurance
        String someString = "JAVA PROGRAMMER";

        Map<Object, Long> result3 = someString.chars().mapToObj(s -> (char) s).collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        // Flatten a List of Lists
        List<List<String>> list3 = Arrays.asList(Arrays.asList("java","programming"),
                Arrays.asList("C++", "JavaScript"),
                Arrays.asList("Go", "Rust"));

        list3.stream().flatMap(x->x.stream()).collect(Collectors.toList()).forEach(
                x->System.out.print(x+" "));
        // ends

        System.out.println();
        List<test3> test3s = Arrays.asList(
                new test3("Alice", Arrays.asList("Java", "Spring")),
                new test3("Bob", Arrays.asList("Python", "Django")),
                new test3("Charlie", Arrays.asList("JavaScript", "React"))
        );

        test3s.stream().flatMap(x->x.skills.stream()).collect(Collectors.toList()).forEach(
               x->System.out.print(x+" "));
        System.out.println();
       Map<String,Long> result5=test3s.stream().flatMap(x->x.getSkills().stream()).collect(Collectors.toMap(x->x,x->(long)x.length()));

        for (Map.Entry<String,Long>re:result5.entrySet()) {
            System.out.println(re.getKey() +" "+re.getValue());
        }
         //ends here

        //Suppose you have a list of Department objects, each with a list of Employee objects filter employee names which are greater than 30 age
        List<Department> departments = Arrays.asList(
                new Department("Engineering", Arrays.asList(new student("Alice", 32), new student("Bob", 25))),
                new Department("HR", Arrays.asList(new student("Charlie", 35), new student("David", 28)))
        );

        departments.stream().flatMap(x->x.getStudents().stream()).filter(x->x.age >30).map(x->x.name).forEach(
                x-> System.out.print(x+" "));
        //ends here
        System.out.println();

        // find the  largest salary based on department
        List<employee1> test4 = Arrays.asList(
                new employee1("Alice",1000,"IT" ),
                new employee1("Bob",3000,"IT"),
                new employee1("Charlie", 6000,"EX"),
                new employee1("Charlie1", 6001,"EX")
        );

          // putifabsent is basically used to get 1 element where it maps that key for EX: IT or else thorw default value
      Optional<employee1> result6=test4.stream().collect(Collectors.groupingBy(x->x.department,Collectors.maxBy(Comparator.comparingDouble(x->x.salary)))).putIfAbsent("IT",Optional.of(new employee1("Alice",1000,"56")));

       Map<Object, Optional<employee1>> result7=test4.stream().collect(Collectors.groupingBy(x->x.department,Collectors.maxBy(Comparator.comparingDouble(x->x.salary))));
        result7.forEach((k,v)->
                System.out.println("key is "+k +" and value is "+ v.get().salary));
        for (Map.Entry<Object,Optional<employee1>> re:result7.entrySet()) {
            System.out.println("key is "+re.getKey() +" and value is "+ re.getValue().get().salary);
        }
        int de = result6.get().salary;
        System.out.println("key is "+de);

        test4.stream().collect(Collectors.groupingBy(x->x.department,Collectors.reducing(BinaryOperator.maxBy(Comparator.comparingInt(x->x.salary))))).forEach(
                (k,v)-> System.out.println("key is based on the reducing"+k +" and value is "+v.get().salary)
        );
        //ends here

        // find the  2dn largest salary based on department
       Map<String, Optional<employee1>> result8=
       test4.stream().collect(Collectors.groupingBy(
               x->x.department,
                       Collectors.collectingAndThen(
               Collectors.toList(),
                               list -> list.stream().sorted(Comparator.comparingInt(x->x.getSalary()).reversed()).skip(1).findFirst()
                       )

               )
       );

        result8.forEach((k,v)->
                System.out.println("key issss "+k +" and value is "+ v.get().salary));

        Map<String, Optional<employee1>> secondHighestSalaryByDepartment = test4.stream()
                .collect(Collectors.groupingBy(
                        x -> x.department,
                        Collectors.mapping(
                                x -> x,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list -> list.stream()
                                                .sorted(Comparator.comparingInt(e -> e.salary)) // Sort in descending order
                                                .skip(1) // Skip the highest salary
                                                .findFirst() // Get the second highest salary
                                )
                        )
                ));

         // ends here

        // to find frequency of occurance
        int[] array1 = {3,1,2,4,3};

        Optional<Integer> result68=Arrays.stream(array1).sorted().boxed().collect(Collectors.groupingBy(x->x,Collectors.counting())).entrySet().stream().filter(it->it.getValue()>1).findFirst().map(it->it.getKey());

        System.out.println("repeat occurance is "+result68.get());

        List<Integer> result67= Arrays.stream(array1).sorted().boxed().collect(Collectors.toList()); // 1,2 ,3,3,4
        for(int i=0;i<result67.size();i++){
            if(result67.get(i)!=(i+1)){
                System.out.println("missing value is "+(i+1));
            }
        }
        //ends here

         // starts
        int[] arr={3, 4, 6, 7, 9, 12, 16, 17} ;int  target = 6;

        Optional<Integer> re=Arrays.stream(arr).filter(it->it== target).boxed().findFirst();

        System.out.println(re.get());
        // ends here








        

    }

    public static void overlapped(List<intervals> num1){

        num1.sort(Comparator.comparingInt(x->x.start));

       // Collections.sort(num1,Comparator.comparing(x->x.start));

        List<intervals> result= new ArrayList<>();

        for(int i=0;i<num1.size()-1;i++){

            if( (num1.get(i).end) >(num1.get(i+1).start)){
                result.add(new intervals(num1.get(i).start,num1.get(i+1).end));
            }
            else {
                result.add(new intervals(num1.get(i+1).start,num1.get(i+1).end));
            }
        }

        for(int i=0;i<result.size();i++){
            System.out.println(result.get(i).start + " " + result.get(i).end);

        }

    }


}

 class intervals {
    int start;
    int end;

    public intervals(int start,int end) {
        this.start = start;
        this.end=end;
    }

 }

class employee {
    String name;
    int salary;

    public employee(String start,int end) {
        this.name = start;
        this.salary=end;
    }

}

class test3 {

    String name;
    List<String> skills;

    test3(String name, List<String> skills) {
        this.name = name;
        this.skills = skills;
    }

    public List<String> getSkills() {
        return skills;
    }
}


class Department {
    String name;
    List<student> students;

    Department(String name, List<student> students) {
        this.name = name;
        this.students = students;
    }

    public List<student> getStudents() {
        return students;

    }
}

class student {
    String name;
    int age;

    student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class employee1 {
    String name;
    int salary;
    String department;


    public employee1(String name,int end,String department) {
        this.name = name;
        this.salary=end;
        this.department=department;
    }

    public int getSalary() {
        return salary;
    }






}