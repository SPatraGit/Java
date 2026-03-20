package com.loops;

import java.util.Scanner;

public class StrongNumber {
	public static void main(String[] args) {
		
		int rem, res = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		
		int num = n;
		
		while(n>0) {
			rem = n%10;
			
			int mul=1;
			for(int i=1; i<=rem; i++) {
				mul = mul*i;
			}
			res = res + mul;
			n=n/10;
		}
		if(num == res) {
			System.out.println("The number is Strong Number");
		}else {
			System.out.println("The number is not a  Strong Number");
		}
	}
}