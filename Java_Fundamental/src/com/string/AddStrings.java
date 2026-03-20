package com.string;

import java.util.Scanner;

public class AddStrings {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter your first name: ");
		String f = sc.nextLine();
		System.out.println("Enter your last name: ");
		String l = sc.nextLine();
		String n = f + l;
		System.out.println("Your Name is "+n);
	}
}
