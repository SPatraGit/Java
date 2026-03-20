package com.array;

import java.util.Scanner;

public class ArrayElementsAvarage {
public static void main(String[] args) {
	int sum = 0;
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
		double avg = sum/size;
		
		System.out.println();
		for(int i=0; i<size; i++) {
			System.out.println("Element "+i+" :"+number[i]);
		}
		System.out.println("Avarage of array elements is "+avg);
	}
}