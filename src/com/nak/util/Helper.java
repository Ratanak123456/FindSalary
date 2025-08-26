package com.nak.util;

import java.util.Scanner;

public class Helper {
    private final static Scanner scanner = new Scanner(System.in);
    public static double inputSalary(String label ){
        while (true){
            try {
                System.out.print(label);
                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Invaild Input.");
            }
        }
    }

    public static int inputHours(String label){
        while (true){
            try {
                System.out.print(label);
                int hours = Integer.parseInt(scanner.nextLine());
                if (hours >= 0 && hours <= 60){
                    return hours;
                }else {
                    System.out.println("Hours must be between 1 to 60.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invaild Input.");
            }
        }
    }

    public static double salaryPerWeek (int hours , double baseSalary){
        double totalSalary = 0;
        double baseSalaryPerWeek = baseSalary/4;
        if (hours > 40){
            totalSalary = baseSalaryPerWeek * 1.5 + (hours*8) ;
        }else{
            totalSalary = baseSalaryPerWeek + (hours*8);
        }
        return totalSalary;
    }
    public static double monthSalary (double x , double y , double z, double a ){
        return x + y + z + a;
    }
}
