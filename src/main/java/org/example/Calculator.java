package org.example;

public class Calculator {

    // Soma
    public int add(int x, int y) {
        return x + y;
    }

    // Subtração
    public int sous(int x, int y) {
        return x - y;
    }

    // Multiplicação
    public int multi(int x, int y) {
        return x * y;
    }

    // Divisão (lança exceção se divisor for zero)
    public int divi(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Division by zero!");
        }
        return x / y;
    }
}

/*

import java.util.Scanner;

public class Calculator {
    private int result;
    private Scanner scanner = new Scanner(System.in);

    public int add (){
            System.out.print("Enter the first number: ");
            int x = scanner.nextInt();
            System.out.print("Enter the second number: ");
            int y = scanner.nextInt();
            return x + y;
    }

    public int sous (){
        System.out.print("Enter the first number: ");
        int x = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int y = scanner.nextInt();
        return x-y;
    }

    public int multi (){
        System.out.print("Enter the first number: ");
        int x = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int y = scanner.nextInt();
        return x*y;
    }

    public int divi() {
        System.out.print("Enter the first number: ");
        int x = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int y = scanner.nextInt();
        if (y == 0) {
            System.out.println("Error: division by zero!");
            return 0; // ou lance uma exceção
        }
        return x / y;
    }



}

*/
