package com.java.JavaFeaturesPractical.FunctionalInterface;

import com.java.JavaFeaturesPractical.data.Student;
import com.java.JavaFeaturesPractical.data.StudentDataBase;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {

    //part2
    static Consumer<Student> consumerName = (s) -> System.out.print(s.getName());
    static Consumer<Student> consumerGrade = (s) -> System.out.print(s.getGradeLevel());
    static Consumer<Student> consumerGpa = (s) -> System.out.print(s.getGpa());
    static Consumer<Student> consumerActivities = (s) -> System.out.print(s.getActivities());
    static Consumer<Student> newLine =s -> System.out.println();
    static Consumer<Student> space =s -> System.out.print(" ");
    static Consumer<Student> seperator =s -> System.out.print(" - ");


    public static void printStudentsName(List<Student> students) {
        students.forEach(consumerName.andThen(space).andThen(seperator));
        System.out.println();
    }

    public static void printStudentsNameAndActivities(List<Student> students) {
        students.forEach(consumerName.andThen(seperator).andThen(consumerActivities));
    }

    public static void printConsumerPart1(){
        //using before java 8 anonymous fn
        Consumer<String> consumer= new Consumer<String>(){
            @Override
            public void accept(String a){
                System.out.println(a.toUpperCase());
            }
        };
        consumer.accept("farooq");
        //using lambda fn
        Consumer<String> consumer1=(s)-> System.out.println(s.toUpperCase());
        consumer1.accept("sYed");

    }

    public static void main(String[] args) {
        List<Student> students=StudentDataBase.getAllStudents();
        printStudentsName(students);
        printStudentsNameAndActivities(students);
    }
}

