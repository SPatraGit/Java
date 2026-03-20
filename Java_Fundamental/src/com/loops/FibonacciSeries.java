package com.loops;

import java.util.Scanner;

public class FibonacciSeries {
	public static void main(String[] args) {
		int res=0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the term: ");
		int n = sc.nextInt();
		
		int f = 0;
		int s  = 1;
		System.out.println(f);
		System.out.println(s);
		
		for(int i=0; i<n; i++) {
			res = f + s;
			f = s;
			s = res;
			System.out.println(res);
		}
	}
}