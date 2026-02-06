package com.mycompany.lab3.views;

import java.util.Scanner;

public class MainMenuView {
    private Scanner scanner;

    public MainMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    // Display main menu

    public void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          SOFTWARE DEVELOPER MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));
        System.out.println("1.  List all Developers");
        System.out.println("2.  Add a new Developer");
        System.out.println("3.  Search for a Developer by ID");
        System.out.println("4.  Update a Developer's salary by ID");
        System.out.println("5.  List all Developers by Language");
        System.out.println("6.  Add a new Project");
        System.out.println("7.  List all Projects by Developer (Grouped)");
        System.out.println("8.  Calculate Total Experience by Dev ID");
        System.out.println("9.  Remove a Developer by ID");
        System.out.println("10. Sort Developers by Salary");
        System.out.println("11. Save data to files");
        System.out.println("12. Quit program");
        System.out.println("=".repeat(60));
    }

    // Get menu choice from user
    public int getMenuChoice() {
        System.out.print("Enter your choice (1-12): ");
        String input = scanner.nextLine().trim();
        
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public Integer getIntInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public boolean getConfirmation(String message) {
        System.out.print(message + " (Y/N): ");
        String input = scanner.nextLine().trim().toUpperCase();
        return input.equals("Y") || input.equals("YES");
    }

    public void displaySuccess(String message) {
        System.out.println("\n[SUCCESS] " + message + "\n");
    }

    public void displayError(String message) {
        System.out.println("\n[ERROR] " + message + "\n");
    }

    public void displayInfo(String message) {
        System.out.println("\n[INFO] " + message + "\n");
    }

    public void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

}
