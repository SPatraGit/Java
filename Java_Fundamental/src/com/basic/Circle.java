package com.basic;
import java.util.*;
public class Circle {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.print("Enter circle radius: ");
		int r = sc.nextInt();
		
		double a = 3.14*r*r;
		double p = 2*3.14*r;
		System.out.println("Area of the circle is "+a);
		System.out.println("Perimeter of the circle is "+p);
	}
}