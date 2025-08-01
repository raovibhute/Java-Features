package org.example.lambda;

public class LambdaExpression {

    public static void main(String[] args) {

        //without lambda expression
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("without lambda expression");
            }
        };

        //with lambda expression
        Runnable r2 = () -> System.out.println("with lambda expression");

        r1.run();
        r2.run();
    }
}
