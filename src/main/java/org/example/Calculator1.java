package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        //A mortgage calculator

        //m is the monthly payment
        //p is the principal amount = principal
        //r is the interest rate = interestRate
        //n is the loan length = loanLength

        //M = P[r(1+r)^n] / [(1+r)^n-1]

        Scanner number = new Scanner(System.in);
        System.out.println("Enter your principal amount: ");
        double principal = number.nextDouble();

        System.out.println("Enter your interest rate: ");
        double interestRate = number.nextDouble();

        System.out.println("Enter your loan length in year: ");
        double loanLength = number.nextDouble();

        double r = (interestRate / 100) / 12;
        double n = loanLength * 12;

        //Total Interest = (M * n) - P
       // M = P[r(1+r)^n] / [(1+r)^n-1]

        double M = principal *(r*(Math.pow((r+1),n)) / (Math.pow((r+1),n)-1));

        double totalInterestRate = (M * n) - principal;

        System.out.println("This is your monthly payment: " + M);
        System.out.println("This is your total interest paid: "+ totalInterestRate);

        System.out.println("Thank you for using Nicole's mortgage calculator!");





    }

}
