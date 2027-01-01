package com.java.JavaFeaturesPractical.FunctionalInterface;

import com.java.JavaFeaturesPractical.data.Student;
import com.java.JavaFeaturesPractical.data.StudentDataBase;

import java.util.List;
import java.util.function.BiConsumer;

public class BiConsumerExample {
    public static void main(String[] args) {

        BiConsumer<String,String> biConsumer1=(a,b)-> System.out.println(a+" "+b);
        biConsumer1.accept("farooq","syed");

        BiConsumer<String, List<String>> biConsumer2= (a,b)-> System.out.println(a+" : "+b);
        List<Student> students= StudentDataBase.getAllStudents();
        students.forEach((student)->biConsumer2.accept(student.getName(),student.getActivities()));
    }
}
