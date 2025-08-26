package com.nak;

import com.nak.util.Helper;

public class Main {
    public static void main(String[] args) {
        double baseSalary = Helper.inputSalary("Enter your salary: ");
        int hourWeek1 = Helper.inputHours("Enter Your hour Week1: ");
        int hourWeek2 = Helper.inputHours("Enter Your hour Week2: ");
        int hourWeek3 = Helper.inputHours("Enter Your hour Week3: ");
        int hourWeek4 = Helper.inputHours("Enter Your hour Week4: ");
        int allHours = hourWeek1 + hourWeek2 + hourWeek3 + hourWeek4 ;
        double totalSalary = 0;
        if (allHours > 40){
            totalSalary = baseSalary * 1.5 + (allHours*8) ;
        }else{
            totalSalary = baseSalary + (allHours*8);
        }
        System.out.println("Your salary this Month: " + totalSalary);
    }
}