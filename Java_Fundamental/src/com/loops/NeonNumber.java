package com.loops;

import java.util.Scanner;

public class NeonNumber {
	public static void main(String[] args) {
		int rem , res = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		
		int num = n;
		
		double sq = Math.pow(n, 2);
		int f = (int) sq;
		System.out.println("Square of the number is "+f);
		
		while(f>0) {
			rem = f%10;
			f = f/10;
			res = res + rem;
		}
		if( num == res) {
			System.out.println("The number is Neon Number");
		}else {
			System.out.println("The number is not a Neon Number");
		}
	}
}