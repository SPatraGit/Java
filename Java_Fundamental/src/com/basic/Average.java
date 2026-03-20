package com.basic;
import java.util.*;
public class Average {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 1st number: ");
		int num1 = sc.nextInt();
		System.out.println("Enter 2nd number: ");
		int num2 = sc.nextInt();
		System.out.println("Enter 3rd number: ");
		int num3 = sc.nextInt();
		
		double av = (num1+num2+num3)/3;
		System.out.println("Avaerage of three numbers is "+av);
		}
}