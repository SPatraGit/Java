package com.loops;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		int rem, res = 0 ;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		int i = n;
		while(n>0) {
			rem = n%10;
			n = n/10;
			res = res*10 + rem;
		}
		System.out.println(i+" reverse number is "+res);
	}
}