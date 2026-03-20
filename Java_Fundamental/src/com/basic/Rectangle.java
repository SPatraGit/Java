package com.basic;
import java.util.*;
public class Rectangle {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter length: ");
		int l = sc.nextInt();
		System.out.println("Enter width: ");
		int w = sc.nextInt();
		
		int a = l*w;
		int p = 2*(l+w);
		
		System.out.println("Rectangle area is "+a);
		System.out.println("Rectangle perimeter is "+p);
		}
}