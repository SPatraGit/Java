package com.basic;
import java.util.*;
public class CelsiusFahrenheit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter celsius temperature: ");
		int c = sc.nextInt();
		double f = (c*1.8)+32;
		System.out.println("Fahrenheit temperature is "+f);
	}
}