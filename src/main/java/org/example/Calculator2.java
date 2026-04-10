package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculator2 {
    public static void main(String[] args) {
        //calculator 2
        Scanner formula = new Scanner(System.in);
        // p = initial deposit
        //r = annualinterest rate
        //t = years
        //n = timesCompounding
        //R = daily interest rate

        System.out.println("What is your intial deposit?");
        double p = formula.nextDouble();

        System.out.println("What is your interest rate?");
        double r = formula.nextDouble();

        System.out.println("For how many years?");
        double t = formula.nextDouble();

        //FV = P(1 + r/n)^(n*t)
        r = r/100;
        double futureValeOfDeposit = p * Math.pow((1+r / 365), 365 * t );

        //Total Interest = FV - P
        double totalInterestEarned = futureValeOfDeposit - p;

        System.out.println("The future value of the deposit is " + futureValeOfDeposit);
        System.out.println("The total interest earned: "+ totalInterestEarned);
        System.out.println("Thank you for using Nicole's calculator part 2!");
    }




    }

