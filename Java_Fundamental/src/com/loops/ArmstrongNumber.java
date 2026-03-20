package com.loops;

import java.util.Scanner;

public class ArmstrongNumber {
	public static void main(String[] args) {
		int rem;
		double res=0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter digits of the number: ");
		int i = sc.nextInt();
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		
		int num = n;
		
		while(n>0) {
			rem = n%10;
			n = n/10;
			res = res + Math.pow(rem, i);
		}
		if(num == res) {
			System.out.println("The number is Armstrong Number");
		}else {
			System.out.println("The number is not a Armstrong Number");
		}
	}
}