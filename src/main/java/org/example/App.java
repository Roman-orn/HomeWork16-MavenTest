package org.example;


public class App {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();
        double a = 5;
        double b = 2;

        System.out.printf("a = %.2f;\nb = %.2f;\n", a, b);
        System.out.println("1) a + b = " + calculator.addNumber(a, b));
        System.out.println("2) a - b = " + calculator.subtractingNumber(a, b));
        System.out.println("3) a * b = " + calculator.multiplyNumber(a, b));
        System.out.println("4) a / b = " + calculator.divideNumber(a, b));
    }
}
