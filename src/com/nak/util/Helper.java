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
}
