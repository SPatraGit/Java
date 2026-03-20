package com.array;

import java.util.Scanner;

public class Array2DElementsPrint {
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array rows: ");
		int row = sc.nextInt();
		System.out.println("Enter Array columns: ");
		int column = sc.nextInt();
		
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
	}
}