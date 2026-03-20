package com.string;

import java.util.Scanner;

public class PrintString {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter your name: ");
		String n = sc.nextLine();
		System.out.println("Your Name is "+n);
	}
}