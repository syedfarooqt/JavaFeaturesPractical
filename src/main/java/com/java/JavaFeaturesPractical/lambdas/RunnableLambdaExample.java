package com.java.JavaFeaturesPractical.lambdas;

public class RunnableLambdaExample {
    public static void main(String[] args) {
        /*
        * prior to Java 8
         */
        Runnable runnable=new Runnable() {
//            @Override
            public void run(int a,int b){
                System.out.println("Runnable prior to java 8 with anonymous fn int"+a);
            }
            @Override
            public void run(){
               System.out.println("Runnable prior to java 8 with anonymous fn");
            }

            public void run(int a){
                System.out.println("Runnable prior to java 8 with anonymous fn int"+a);
            }

        };

        /*
        * Java 8 - lambda
         */
        Runnable runnable2=()->{
            System.out.println("Runnable 2 using lambda");
        };
        Runnable runnable3=()-> System.out.println("Runnable 3 using lambda");;


        new Thread(runnable).start();

        new Thread(runnable2).start();
        new Thread(runnable3).start();


        new Thread(new Runnable(){
            public void run(){
                System.out.println("old way to implemnt direct runnable inisde thread");
            }
        }).start();

        new Thread(()-> System.out.println("adv runnable with thread inside method")).start();

//        Runnable runnableN =
        new Runnable() {

            @Override
            public void run() {
                System.out.println("runnableN");
            }
        }.run();
              Runnable run=()-> System.out.println("runnable direct running without thread");
              run.run();
    }
}
