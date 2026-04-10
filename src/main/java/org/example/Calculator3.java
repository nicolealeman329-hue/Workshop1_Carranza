package org.example;

import java.util.Scanner;

public class Calculator3 {
    public static void main(String[] args) {
        //calculator 3
        //pv = present value
        //pmt = monthly payout amount

        //r = monthly interest rate (annual interest rate/12 and then/100)
        //n = # of monthly payments

        Scanner info = new Scanner(System.in);

        System.out.println("What is the monthly payout amount?");
        double pmt = info.nextDouble();

        System.out.println("What is the expected interest rate?");
        double r = info.nextDouble();

        System.out.println("Enter the number of years to pay out: ");
        double t = info.nextDouble();

        //converting
        r = r / 12 / 100;

        //total # monthly payments
        double n = t * 12;

        //PV = PMT × [(1 - (1 + r)^(-n)) / r]
        double pv = pmt * (1- Math.pow(1+r, -n))/ r;

        System.out.println("The present value of the annuity is: "+ pv);
        System.out.println("Thank you for using Nicole's calculator part 3!");
        System.out.println("Have a wonderful day:)");

    }
}
