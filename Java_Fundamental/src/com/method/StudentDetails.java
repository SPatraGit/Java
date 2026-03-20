package com.method;

import java.util.Scanner;

public class StudentDetails {
	
	public static String studentName() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name: ");
		String name = sc.nextLine();
		return name;
	}
	public static int studentRollNumber()  {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Roll Number: ");
		int roll = sc.nextInt();
		return roll;
	}
	public static double studentSgpaPercentage()  {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Marks in Physics: ");
		double phy = sc.nextInt();
		System.out.println("Enter Student Marks in Mathematics: ");
		double math = sc.nextInt();
		System.out.println("Enter Student Marks in Chemistry: ");
		double che = sc.nextInt();
		System.out.println("Enter Student Marks in Biology: ");
		double bio = sc.nextInt();
		System.out.println("Enter Student Marks in Bengali: ");
		double ben = sc.nextInt();
		System.out.println("Enter Student Marks in English: ");
		double eng = sc.nextInt();
		
		double sgpa = (phy + math + che + bio + ben + eng)/6;
		return sgpa;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String name = studentName();
		int roll = studentRollNumber();
		double sgpa = studentSgpaPercentage();
		
		System.out.println("Student Name: "+name);
		System.out.println("Student Roll Number: "+roll);
		System.out.println("Student SGPA Percentage: "+sgpa+" %");
		
	}
}