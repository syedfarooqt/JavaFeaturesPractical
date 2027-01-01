package com.java.JavaFeaturesPractical.FunctionalInterface;

import java.util.function.Predicate;

public class PredicateExample {
    static Predicate<Integer> predicateEvenNoOrNot =(s)-> s%2==0;

    static Predicate<Integer> predicateDivisibleBy5 =(s)-> s%5==0;

    public static void predicateAnd() {
        System.out.println("predicateAnd : ");
        System.out.println(predicateEvenNoOrNot.test(4));
        System.out.println(predicateDivisibleBy5.and(predicateEvenNoOrNot).test(10));//predicate chaining
        System.out.println(predicateDivisibleBy5.and(predicateEvenNoOrNot).test(4));
    }
    public static void predicateOr() {
        System.out.println("predicateOr : ");
        System.out.println(predicateDivisibleBy5.or(predicateEvenNoOrNot).test(10));
        System.out.println(predicateDivisibleBy5.or(predicateEvenNoOrNot).test(9));
    }
    public static void predicateNegate() {
        System.out.println("predicateNegate : ");
        System.out.println(predicateDivisibleBy5.or(predicateEvenNoOrNot).negate().test(9));
    }
    public static void main(String[] args) {
        predicateAnd();
        predicateOr();
        predicateNegate();

    }
}
