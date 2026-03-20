package com.loops;
import java.util.Scanner;

public class SpyNumber {
	public static void main(String[] args) {
		int rem, mul=1, sum=0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		
		while(n>0) {
			rem = n%10;
			n=n/10;
			
			mul = mul*rem;
			sum = sum+rem;
		}
		if(mul == sum) {
			System.out.println("The number is Spy Number");
		}else {
			System.out.println("The number is not a Spy Number");
		}
	}
}