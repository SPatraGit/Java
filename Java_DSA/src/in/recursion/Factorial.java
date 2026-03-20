package in.recursion;

import java.util.Scanner;

public class Factorial {
	
	public static int factorialCalculate(int n) {
		if (n == 0 || n == 1)
            return 1;
        return n * factorialCalculate(n - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		
		int fact = factorialCalculate(n);
		System.out.println("Factorial of the number is "+fact);
	}
}