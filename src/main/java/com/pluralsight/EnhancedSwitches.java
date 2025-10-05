package com.pluralsight;

import java.util.Scanner;

public class EnhancedSwitches {

    public static void main(String[]args){

         //enhanced switches

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter what day of the week it is: ");
        String dayOfTheWeek = scanner.nextLine();

        switch (dayOfTheWeek){
            case "Monday" , "Tuesday" , "Wednesday" , "Thursday" , "Friday" -> System.out.println("It is a weekday");
            case "Saturday", "Sunday"  -> System.out.println("It is the weekend");
            default -> System.out.println(dayOfTheWeek + " Is not a day ");
        }

    }

}
