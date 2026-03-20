package com.string;

import java.util.Scanner;

public class GetString {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter your name: ");
		String n = sc.nextLine();
		String newString = n.substring(0, 8);
		System.out.println("Your Name is "+newString);
	}
}
