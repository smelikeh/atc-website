/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project1;
import java.util.Scanner;

//importing scanner library so i can take inputs//

public class Project1 {

    public static void main(String[] args) {
        Scanner myscanner = new Scanner(System.in);
        boolean keeprunning = true;
        //while loop used to make sure that user can continue using//
        while (keeprunning) {
            System.out.println("Welcome to Melikeh Calculator\n"
                    + "This is a VERY basic Calc, only for + - / * \n");

            System.out.print("Please enter your first value: ");
            int val1 = myscanner.nextInt();

            
            System.out.print("Please enter your arithmetic option\n"
                    + "1 for addition\n"
                    + "2 for subtraction\n"
                    + "3 for division\n"
                    + "4 for multiplication\n"
                    + "Your choice: ");
            int arithmetic = myscanner.nextInt();

            System.out.print("Please enter your second value: ");
            int val2 = myscanner.nextInt();

            int sum = 0;

            //case loop used for several inputs, i used this to define arithmetic symbol for the calculator//
            switch (arithmetic) {
                case 1:
                    sum = val1 + val2;
                    break;
                case 2:
                    sum = val1 - val2;
                    break;
                case 3:
                    if (val2 != 0) {
                        sum = val1 / val2;
                    } else {
                        System.out.println("Error: Division by zero!");
                        continue; // restart loop
                    }
                    break;
                case 4:
                    sum = val1 * val2;
                    break;
                default:
                    System.out.println("Invalid choice!");
                    continue; // restart loop
            }

            System.out.println("\nAnswer: " + sum);

            // clear newline from buffer
            myscanner.nextLine();

            //This is used to determine if the user wants to continue//
            //Get the input then either keep keeprunning variable to true or fasle to end the while loop//
            System.out.print("\nWould you like to continue? (yes/no): ");
            String input = myscanner.nextLine().trim().toLowerCase();

            if (input.equals("no")) {
                keeprunning = false;
                System.out.println("Program stopped.");
            } else if (input.equals("yes")) {
                System.out.println("Restarting, thank you\n");
            } else {
                System.out.println("Invalid input. Exiting by default.");
                keeprunning = false;
            }
        }

        myscanner.close();
    }
}
