package com.loops;

import java.util.Scanner;

public class PascalTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of rows: ");
		int n = sc.nextInt();
		
		for(int i = 0; i < n; i++) {

            int num = 1;

            for(int s = 0; s < n-i; s++) {
                System.out.print(" ");
            }

            for(int j = 0; j <= i; j++) {

                System.out.print(num + " ");
                num = num * (i - j) / (j + 1);
            }

            System.out.println();
        }
	}
}