package com.conditions;

import java.util.Scanner;

public class BuzzNumber {
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		
		if (n%10 == 7 || n%7 == 0) {
			System.out.println("The number is Buzz Number");
		}else {
			System.out.println("The number is not a Buzz Number");
		}
	}
}