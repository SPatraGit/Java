package com.method;
import java.util.Scanner;

public class CompoundInterest {

    public static double calculateAmount(double p, double r, int n, int t) {

        r = r / 100;

        double a = p * Math.pow((1 + r / n), n * t);

        return a;
    }

    public static double calculateInterest(double p, double a){
        return a - p;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Principal: ");
        double p = sc.nextDouble();

        System.out.println("Enter the annual interest rate (%): ");
        double r = sc.nextDouble();

        System.out.println("Enter the time in years: ");
        int t = sc.nextInt();

        System.out.println("Enter the compounding frequency per year: ");
        int n = sc.nextInt();

        double a = calculateAmount(p, r, n, t);
        double i = calculateInterest(p, a);

        System.out.println("Total Amount = " + a);
        System.out.println("Compound Interest = " + i);
    }
}
