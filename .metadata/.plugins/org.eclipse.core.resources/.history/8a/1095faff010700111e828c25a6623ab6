package com.loops;
import java.util.Scanner;

public class PrimeNum {
	public static void main(String[] args) {
		int flag = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			if(n%i == 0) {
				flag = flag + 1;
			}else {
				continue;
			}
		}
		if(flag == 2) {
			System.out.println("The number is Prime Number");
		}else {
			System.out.println("The number is not a Prime Number");
		}
	}
}