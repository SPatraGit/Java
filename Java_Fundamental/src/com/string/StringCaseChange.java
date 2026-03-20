package com.string;

import java.util.Scanner;

public class StringCaseChange {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter your name: ");
		String n = sc.nextLine();
		String newString = n.toLowerCase();
		System.out.println("Your Name is "+newString);
		String newString1 = n.toUpperCase();
		System.out.println("Your Name is "+newString1);
	}
}
