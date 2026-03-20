package com.array;

import java.util.Scanner;

public class ArrayElementsPrint {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array size: ");
		int size = sc.nextInt();
		
		int[] number = new int[size];
		
		for(int i=0; i<size; i++) {
			System.out.print("Element "+i+" :");
			number[i] = sc.nextInt();
		}
		System.out.println();
		for(int i=0; i<size; i++) {
			System.out.println("Element "+i+" :"+number[i]);
		}
	}
}