package com.java.JavaFeaturesPractical.java8.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamsPracticalProblemsLvl2 {
    public static void main(String[] args) {
//        Level 2 – Intermediate (11–20)
//        Intermediate
//        11. Find the sum of all numbers
//•	Input: [10, 20, 30, 40, 50]
//•	Output: 150

        int[] input11 = {10, 20, 30, 40, 50};
        int output11 = Arrays.stream(input11)
                .sum();
//        System.out.println(output11);

//        12. Find the maximum number
//•	Input: [10, 50, 30, 90, 20]
//•	Output: 90
        int[] input12 = {10, 50, 30, 90, 20};
        int output12 = Arrays.stream(input12)
                .max()
                .orElse(0);
//        System.out.println(output12);

//        13. Find the minimum number
//•	Input: [10, 50, 30, 90, 20]
//•	Output: 10
        int[] input13 = {10, 50, 30, 90, 20};
        int output13 = Arrays.stream(input13)
                .min()
                .orElse(0);
//        System.out.println(output13);


//        14. Find the average of numbers
//•	Input: [10, 20, 30, 40, 50]
//•	Output: 30.0
        int[] input14 = {10, 20, 30, 40, 50};
        double output14 = Arrays.stream(input14)
                .average()
                .orElse(0.0);
//        System.out.println(output14);


//        15. Find the second-highest distinct number
//•	Input: [10, 50, 30, 90, 90, 20]
//•	Output: 50
        int[] input15 = {10, 50, 30, 90, 90, 20};
        Integer output15 = Arrays.stream(input15)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0);
//        System.out.println(output15);


//        16. Find the second-lowest distinct number
//•	Input: [10, 50, 30, 90, 10, 20]
//•	Output: 20
        int[] input16 = {10, 50, 30, 90, 10, 20};
        Integer output16 = Arrays.stream(input16)
                .distinct()
                .boxed()
                .sorted()
                .skip(1)
                .findFirst()
                .orElse(0);
//        System.out.println(output16);

//        17. Find the first element
//•	Input: [100, 200, 300, 400]
//•	Output: 100
        int[] input17 = {100, 200, 300, 400};
        Integer output17 = Arrays.stream(input17)
                .findFirst()
                .orElse(0);
//        System.out.println(output17);

//        18. Find the first non-empty string
//•	Input: ["", "Java", "", "Spring", "Boot"]
//•	Output: "Java"
        String[] input18 = {"", "Java", "", "Spring", "Boot"};
        String output18 = Arrays.stream(input18)
                .filter(word -> !(word.isEmpty()))
                .findFirst()
                .orElse("no value");
//        System.out.println(output18);

//        19. Skip the first 3 elements
//•	Input: [10, 20, 30, 40, 50, 60]
//•	Output: [40, 50, 60]
        int[] input19 = {10, 20, 30, 40, 50, 60};
        int[] output19 = Arrays.stream(input19)
                .skip(3)
                .toArray();
//        for(int n:output19){
//            System.out.println(n);
//        }

//        20. Get the first 5 elements
//•	Input: [10, 20, 30, 40, 50, 60, 70]
//•	Output: [10, 20, 30, 40, 50]

        int[] input20 = {10, 20, 30, 40, 50, 60, 70};
        int[] output20=Arrays.stream(input20)
                .limit(5)
                .toArray();

//        for(int n:output20){
//            System.out.println(n);
//        }



        //some of the methods used here
        //1.sum() -> to array values in the stream and return int value.
        //2.max() -> to find the max value but returns optionalInt so must return orElse(def value) to receive as int
        //3.orElse() -> Returns the value if present; otherwise, returns specified default value.
        //4.min() -> same wise min of the list or array
        //5.average() -> to find the average of the list or array
        //6.skip(n) -> to leave the value with the n mentioned, and takes the after value as Stream of Integer
        //7.findFirst() -> to find the first value of list of values
        //8.String.isEmpty() -> string method to find the empty string
        //9.limit() -> to limit the values to consider for storing in array or any output


    }
}
