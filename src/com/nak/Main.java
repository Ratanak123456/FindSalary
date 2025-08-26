package com.nak;

import com.nak.util.Helper;

public class Main {
    public static void main(String[] args) {
        double baseSalary = Helper.inputSalary("Enter your salary: ");
        int hourWeek1 = Helper.inputHours("Enter Your working hours Week1: ");
        int hourWeek2 = Helper.inputHours("Enter Your working hours Week2: ");
        int hourWeek3 = Helper.inputHours("Enter Your working hours Week3: ");
        int hourWeek4 = Helper.inputHours("Enter Your working hours Week4: ");

        double salaryWeek1 = Helper.salaryPerWeek(hourWeek1 , baseSalary);
        double salaryWeek2 = Helper.salaryPerWeek(hourWeek2 , baseSalary);
        double salaryWeek3 = Helper.salaryPerWeek(hourWeek3 , baseSalary);
        double salaryWeek4 = Helper.salaryPerWeek(hourWeek4 , baseSalary);

        System.out.println(">>>>>>>[ Salary Each Week ]<<<<<<<");
        System.out.println("Your salary in 1 week is: " + salaryWeek1 + " $");
        System.out.println("Your salary in 2 week is: " + salaryWeek2 + " $");
        System.out.println("Your salary in 3 week is: " + salaryWeek3 + " $");
        System.out.println("Your salary in 4 week is: " + salaryWeek4 + " $");

        System.out.println(">>>>>>>[ Salary This Month ]<<<<<<<");
        System.out.println("Your Salary This Month: " + Helper.monthSalary(salaryWeek1,salaryWeek2,salaryWeek3,salaryWeek4) + " $ ");
    }
}