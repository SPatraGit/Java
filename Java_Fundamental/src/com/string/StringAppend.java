package com.string;

import java.util.Scanner;

public class StringAppend {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());

        System.out.println("Enter your input size: ");
        int k = sc.nextInt();

        for(int i = 1; i <= k; i++) {
            sb.append(i);
        }

        System.out.println("Your New String is " + sb);
    }
}