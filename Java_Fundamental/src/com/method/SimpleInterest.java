package com.method;

import java.util.Scanner;

public class SimpleInterest {
	 public static double calculateInterest(double p, double r, int t) {
		 double i = (p*r*t)/100;
	        return i;
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter the Principal: ");
	        double p = sc.nextDouble();

	        System.out.println("Enter the rate of interest(%): ");
	        double r = sc.nextDouble();

	        System.out.println("Enter the time in years: ");
	        int t = sc.nextInt();


	        double i = calculateInterest(p, r, t);
	        
	        System.out.println("Simple Interest = " + i);
	    }
}