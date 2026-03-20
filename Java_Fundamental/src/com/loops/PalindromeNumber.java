package com.loops;

import java.util.Scanner;

public class PalindromeNumber {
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
		if (i == res) {
			System.out.println("The number is Palindrome Number");
		}else {
			System.out.println("The number is not Palindrome Number");
		}
	}
}