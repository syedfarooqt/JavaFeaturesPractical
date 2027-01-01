package com.java.JavaFeaturesPractical.lambdas;

import java.util.Comparator;
import java.lang.Comparable;

public class ComparatorLambdaExample {
    public static void main(String[] args) {
        Comparator<Integer> comparator=new Comparator<Integer>(){
            public int compare(Integer a,Integer b){
               return  a.compareTo(b);
            }
        };
        System.out.println("comparator of a and b is "+comparator.compare(4,4));

        Comparator<Integer> comparator1=(a,b)-> a.compareTo(b);
        System.out.println("comparator1 of a and b is "+comparator1.compare(4,4));
    }
}
