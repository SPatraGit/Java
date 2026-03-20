package com.loops;
import java.util.Scanner;

public class MultiplicationTable {
	public static void main(String[] args) {
		int mul =1;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter term: ");
		int n = sc.nextInt();
		
		for (int i=1; i<=10; i++) {
			mul = i*n;
			System.out.println(n+ "*" +i+ " = "+mul);
		}
	}
}