package com.conditions;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
		double n1, n2, r;
		char op;
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter first number: ");
		 n1 = sc.nextDouble();
		 System.out.println("Enter second number: ");
		 n2 = sc.nextDouble();
		 System.out.println("Enter an operator(+, -, *, /, %: ");
		 op = sc.next().charAt(0);
		 
		 switch(op) {
		 case '+':
			 r = n1+n2;
			 System.out.println(n1+" + "+n2+" = "+r);
			 break;
		 case '-':
			 r = n1-n2;
			 System.out.println(n1+" - "+n2+" = "+r);
			 break;
		 case '*':
			 r = n1*n2;
			 System.out.println(n1+" * "+n2+" = "+r);
			 break;
		 case '/':
			 r = n1/n2;
			 System.out.println(n1+" / "+n2+" = "+r);
			 break;
		 case '%':
			 r = n1%n2;
			 System.out.println(n1+" % "+n2+" = "+r);
			 break;
		default:
			System.out.println("Error! Invalid Operator");
			break;
		 }
	}
}