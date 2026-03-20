package com.string;

import java.util.Scanner;

public class ModifyString {
		public static void main(String[] args) {
			Scanner sc =  new Scanner(System.in);
			
			System.out.println("Enter your name: ");
			String n = sc.nextLine();
			String newString = n.replace("Snehasis", "Bubai");
			System.out.println("Your Name is "+newString);
		}
	}