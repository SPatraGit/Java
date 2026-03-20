package com.conditions;

import java.util.Scanner;

public class PrintNum_0_9 {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter a number: ");
		 int n = sc.nextInt();
		 
		 switch(n) {
		 case 0:
			 System.out.println(n+" = Zero");
			 break;
		 case 1:
			 System.out.println(n+" = One");
			 break;
		 case 2:
			 System.out.println(n+" = Two");
			 break;
		 case 3:
			 System.out.println(n+" = Three");
			 break;
		 case 4:
			 System.out.println(n+" = Four");
			 break;
		 case 5:
			 System.out.println(n+" = Five");
			 break;
		 case 6:
			 System.out.println(n+" = Six");
			 break;
		 case 7:
			 System.out.println(n+" = Seven");
			 break;
		 case 8:
			 System.out.println(n+" = Eight");
			 break;
		 case 9:
			 System.out.println(n+" = Nine");
			 break;
		 }
	}
}