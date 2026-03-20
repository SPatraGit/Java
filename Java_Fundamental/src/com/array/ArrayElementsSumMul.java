package com.array;

import java.util.Scanner;

public class ArrayElementsSumMul {
public static void main(String[] args) {
		int sum = 0;
		int mul = 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array size: ");
		int size = sc.nextInt();
		
		int[] number = new int[size];
		
		for(int i=0; i<size; i++) {
			System.out.print("Element "+i+" :");
			number[i] = sc.nextInt();
		}
		for(int i=0; i<size; i++) {
			sum = sum + number[i];
		}
		for(int i=0; i<size; i++) {
			mul = mul * number[i];
		}
		
		System.out.println();
		for(int i=0; i<size; i++) {
			System.out.println("Element "+i+" :"+number[i]);
		}
		System.out.println("Sum of All Array elements is "+sum);
		System.out.println("Multiplication of All Array elements is "+mul);
	}
}