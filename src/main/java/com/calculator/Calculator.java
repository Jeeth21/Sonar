package com.calculator;

import java.util.Scanner;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Addition: " + calc.add(a, b));
        System.out.println("Subtraction: " + calc.subtract(a, b));

        sc.close();
    }
    public boolean isPositive(int number) {
    	if (number > 0) {
    	return true;
    	} else if(number < 0){
    	return false;
    	}
    	else if(number > 0){
    	return true;
    	}
    	else {
    	return false;
    	}
    }
}

