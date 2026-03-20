package com.method;
import java.util.Scanner;

public class GrossSalary {
	public static double daCalculate(double bs, double d) {
		double da = bs*(d/100);
		System.out.println("DA is "+da);
		return da;
	}
	public static double hraCalculate(double bs, double h) {
		double hra = bs*(h/100);
		System.out.println("HRA is "+hra);
		return hra;
	}
	public static double grossSalary(double bs, double da, double hra) {
		double gs = bs + da + hra;
		return gs;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter basic salary: ");
		double bs = sc.nextInt();
		System.out.println("Enter DA (%): ");
		double d = sc.nextInt();
		System.out.println("Enter HRA (%): ");
		double h = sc.nextInt();
		
		double da = daCalculate(bs, d);
		double hra = hraCalculate(bs, h);
		double gs = grossSalary(bs, da, hra);
		
		System.out.println("Gross salary is "+gs);
	}

}
