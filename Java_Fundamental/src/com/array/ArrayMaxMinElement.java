package com.array;

import java.util.Scanner;

public class ArrayMaxMinElement {
	
public static int maximumElement(int number[]) {
	int max = number[0];

    for(int i = 1; i < number.length; i++){
        if(number[i] > max){
            max = number[i];
        }
    }
    return max;
}
public static int minimumElement(int number[]) {
	 int min = number[0];

	    for(int i = 1; i < number.length; i++){
	        if(number[i] < min){
	            min = number[i];
	        }
	    }
	    return min;
}
	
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
		System.out.println("Maximum Number = " + maximumElement(number));
		System.out.println("Minimum Number = " + minimumElement(number));
	}
}