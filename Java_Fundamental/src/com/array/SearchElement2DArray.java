package com.array;

import java.util.Scanner;

public class SearchElement2DArray {
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array rows: ");
		int row = sc.nextInt();
		System.out.println("Enter Array columns: ");
		int column = sc.nextInt();
		
		System.out.println("Enter Search Element: ");
		int key = sc.nextInt();
		
		int[][] number = new int[row][column];
		
		for(int i=0; i<row; i++) {
			for(int j=0; j<column; j++) {
				System.out.print("Row "+i+" Column "+j+" :");
				number[i][j] = sc.nextInt();
			}
			System.out.println();
		}
		System.out.println();
		for(int i=0; i<row; i++) {
			for(int j=0; j<column; j++) {
				System.out.print(number[i][j]+" ");
			}
			System.out.println();
		}
		
		for(int i=0; i<row; i++) {
			for(int j=0; j<column; j++) {
				if(number[i][j] == key) {
					System.out.println("Key "+key+" found at location (Row "+i+" , Column "+j+")");
				}
			}
			
		}
	}
}
