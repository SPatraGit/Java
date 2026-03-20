package com.loops;

import java.util.Scanner;

public class SumNaturalNum {
	public static void main(String[] args) {
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter term: ");
		int n = sc.nextInt();
		
		for(int i=0; i<=n; i++) {
			sum = i+sum;
		}
		System.out.println("Sum of "+n+" natural number is "+sum);
	}
}