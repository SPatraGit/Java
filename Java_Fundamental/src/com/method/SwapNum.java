package com.method;

import java.util.Scanner;

public class SwapNum {

    public static void swap(int f, int s) {
        int temp;
        temp = f;
        f = s;
        s = temp;

        System.out.println("After swap numbers: " + f + " " + s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int f = sc.nextInt();

        System.out.println("Enter second number: ");
        int s = sc.nextInt();

        System.out.println("Before swap numbers: " + f + " " + s);

        swap(f, s);
    }
}