package com.java.JavaFeaturesPractical.java8.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamsPracticalProblemsLvl1 {
    public static void main(String[] args) {

//    1. Find all even numbers - done
//•	Input: [10, 15, 20, 25, 30, 35]
//            •	Output: [10, 20, 30]

        int[] input1 = {10, 15, 20, 25, 30, 35};

        int[] output1 = Arrays.stream(input1)
                .filter(no -> no % 2 == 0)
                .toArray();

//        for (int no : output1) {
//            System.out.println(no);
//        }


//    2. Find all odd numbers - done
//•	Input: [10, 15, 20, 25, 30, 35]
//            •	Output: [15, 25, 35]
        int[] input2 = {10, 15, 20, 25, 30, 35};
        List<Integer> output2 = Arrays.stream(input2)
                .filter(no -> no % 2 != 0)
                .boxed()
                .toList();
//        System.out.println(output2);

//    3. Find numbers greater than 50 - done
//•	Input: [10, 55, 30, 75, 90, 20]
//            •	Output: [55, 75, 90]

        int[] input3 = {10, 55, 30, 75, 90, 20};
        int[] output3 = Arrays.stream(input3)
                .filter(no -> no > 50)
                .toArray();
//        for (int n : output3) {
//            System.out.println(n);
//        }

//        4. Convert all strings to uppercase
//•	Input: ["java", "spring", "boot"]
//•	Output: ["JAVA", "SPRING", "BOOT"]


        String[] input4 = {"java", "spring", "boot"};
        String[] output4 = Arrays.stream(input4)
                .map(String::toUpperCase)
                .toArray(String[]::new);

//        for (String n : output4) {
//            System.out.println(n);
//        }

//        5. Convert all strings to lowercase
//•	Input: ["JAVA", "SPRING", "BOOT"]
//•	Output: ["java", "spring", "boot"]
        String[] input5 = {"java", "spring", "boot"};
        String[] output5 = Arrays.stream(input5)
                .map(String::toLowerCase)
                .toArray(String[]::new);
//        for (String n : output5) {
//            System.out.println(n);
//        }

//        6. Find strings starting with 'A'
//•	Input: ["Apple", "Banana", "Avocado", "Mango", "Apricot"]
//•	Output: ["Apple", "Avocado", "Apricot"]

        String[] input6 = {"Apple", "Banana", "Avocado", "Mango", "Apricot"};
        String[] output6 = Arrays.stream(input6)
                .filter(ch -> ch.startsWith("A"))
                .toArray(String[]::new);

//        for (String n : output6) {
//            System.out.println(n);
//        }

//        7. Sort numbers in ascending order
//•	Input: [50, 10, 40, 20, 30]
//•	Output: [10, 20, 30, 40, 50]
        int[] input7 = {50, 10, 40, 20, 30};
        int[] output7 = Arrays.stream(input7)
                .sorted()
                .toArray();

//        for (int n : output7) {
//            System.out.println(n);
//        }

//        8. Sort numbers in descending order
//•	Input: [50, 10, 40, 20, 30]
//•	Output: [50, 40, 30, 20, 10]
        int[] input8 = {50, 10, 40, 20, 30};
        int[] output8 = Arrays.stream(input8)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
//        for (int n : output8) {
//            System.out.println(n);
//        }

//        9. Remove duplicate elements
//•	Input: [10, 20, 10, 30, 20, 40]
//•	Output: [10, 20, 30, 40]
        int[] input9 = {10, 20, 10, 30, 20, 40};
        int[] output9 = Arrays.stream(input9)
                .distinct()
                .toArray();

//        for (int n : output9) {
//            System.out.println(n);
//        }

//        10. Count the elements in a list
//•	Input: [10, 20, 30, 40, 50]
//•	Output: 5
        int[] input10 = {10, 20, 10, 30, 20, 40};
        int output10 = (int)Arrays.stream(input10)
                .count();
//        System.out.println(output10);


        //some of the methods used here
        //1.boxed() -> to convert the primitive value to wrapper obj
        //2.sorted() -> to sort the values in default order
        //3.sorted(comparator.reverseOrder()) -> to sort values in desc order
        //4.count() -> to count the values of the arrays or list
        //5.distinct() -> to remove duplicate from the arrays or list
        //6.mapToInt(Integer::intValue) -> convert one form to int value
        //7.filter() -> to filter out the values from the list
        //8.map() -> to convert from one form to other
        //9.Arrays.stream(arrInput) -> to stream arrays
        //10.collect(Collectors.toList()) -> to store the value in list
        //11.toList() -> to store value directly to list by java 16 method
        //12.toArray() -> to store value in array
        //13. toArray(String[]::new) -> Used to convert a Stream of String objects into a String[] after filtering or processing. Without specifying the array constructor, toArray() returns an Object[].
        //14.String.startsWith() -> string method to find the string with string starts with
    }
}
