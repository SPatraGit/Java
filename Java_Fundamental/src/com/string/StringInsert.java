package com.string;

import java.util.Scanner;

public class StringInsert {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter your name: ");
		StringBuilder sb = new StringBuilder(sc.nextLine());
		System.out.println("Enter your insert items: ");
		String i = sc.nextLine();
		StringBuilder newsb = sb.insert(3, i);
		
		System.out.println("Your New String is "+newsb);
	}
}