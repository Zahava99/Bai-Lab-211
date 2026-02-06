package com.mycompany.lab3.views;

import com.mycompany.lab3.controllers.DeveloperController;
import com.mycompany.lab3.model.Developer;
import com.mycompany.lab3.model.Project;
import com.mycompany.lab3.utils.CurrencyFormat;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeveloperView {
    private DeveloperController controller;
    private Scanner scanner;

    public DeveloperView(DeveloperController controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    // Display all developers in a formatted table
    public void displayDevelopers(List<Developer> developers) {
        if (developers.isEmpty()) {
            System.out.println("No developers found.");
            return;
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("                           DEVELOPER LIST");
        System.out.println("=".repeat(90));
        System.out.printf("%-10s %-25s %-35s %-15s%n", 
            "ID", "Name", "Languages", "Salary (USD)");
        System.out.println("-".repeat(90));

        for (Developer dev : developers) {
            System.out.printf("%-10s %-25s %-35s %,15d%n",
                dev.getDevId(),
                dev.getFullName(),
                dev.getLanguagesAsString(),
                dev.getSalary());
        }
        System.out.println("=".repeat(90));
        System.out.println("Total developers: " + developers.size());
        System.out.println();
    }

    // Display a single developer
    public void displayDeveloper(Developer dev) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  DEVELOPER DETAILS");
        System.out.println("=".repeat(60));
        System.out.println("Developer ID       : " + dev.getDevId());
        System.out.println("Full Name          : " + dev.getFullName());
        System.out.println("Languages          : " + dev.getLanguagesAsString());
        System.out.println("Salary (USD)       : " + CurrencyFormat.formatAmount(dev.getSalary()));
        System.out.println("=".repeat(60));
        System.out.println();
    }

    // Display developers sorted by salary
    public void displayDevelopersSortedBySalary(List<Developer> developers) {
        if (developers.isEmpty()) {
            System.out.println("No developers found.");
            return;
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("                    DEVELOPERS SORTED BY SALARY");
        System.out.println("=".repeat(90));
        System.out.printf("%-10s %-25s %-35s %-15s%n", 
            "ID", "Name", "Languages", "Salary (USD)");
        System.out.println("-".repeat(90));

        for (Developer dev : developers) {
            System.out.printf("%-10s %-25s %-35s %,15d%n",
                dev.getDevId(),
                dev.getFullName(),
                dev.getLanguagesAsString(),
                dev.getSalary());
        }
        System.out.println("=".repeat(90));
        System.out.println();
    }

    // Display developers by language
    public void displayDevelopersByLanguage(List<Developer> developers, String language) {
        if (developers.isEmpty()) {
            System.out.println("No developers found with language: " + language);
            return;
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("           DEVELOPERS WITH LANGUAGE: " + language.toUpperCase());
        System.out.println("=".repeat(90));
        System.out.printf("%-10s %-25s %-35s %-15s%n", 
            "ID", "Name", "Languages", "Salary (USD)");
        System.out.println("-".repeat(90));

        for (Developer dev : developers) {
            System.out.printf("%-10s %-25s %-35s %,15d%n",
                dev.getDevId(),
                dev.getFullName(),
                dev.getLanguagesAsString(),
                dev.getSalary());
        }
        System.out.println("=".repeat(90));
        System.out.println("Total developers: " + developers.size());
        System.out.println();
    }

    // Add a new developer - UI
    public void addDeveloper() {
        System.out.println("\n--- Add New Developer ---");
        
        // Get and validate Developer ID
        String devId = null;
        while (devId == null) {
            System.out.print("Developer ID (e.g., DEV001): ");
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Error: Developer ID cannot be empty!");
            } else if (input.length() != 6) {
                System.out.println("Error: Developer ID must be exactly 6 characters (DEV followed by 3 digits)!");
            } else if (!input.matches("DEV\\d{3}")) {
                System.out.println("Error: Invalid Developer ID format. Must be DEV followed by 3 digits (e.g., DEV001)!");
            } else if (controller.developerExists(input)) {
                System.out.println("Error: Developer ID already exists!");
            } else {
                devId = input;
            }
        }

        // Get and validate Full Name
        String fullName = null;
        while (fullName == null) {
            System.out.print("Full Name: ");
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Error: Full Name cannot be empty!");
            } else {
                String[] words = input.trim().split("\\s+");
                if (words.length < 2) {
                    System.out.println("Error: Full Name must contain at least two words (first and last name)!");
                } else {
                    fullName = input;
                }
            }
        }

        // Get and validate Programming Languages
        List<String> languages = null;
        while (languages == null) {
            System.out.print("Programming Languages (comma-separated): ");
            String langInput = scanner.nextLine().trim();
            
            if (langInput.isEmpty()) {
                System.out.println("Error: Programming Languages cannot be empty!");
            } else {
                List<String> tempLanguages = new ArrayList<>();
                for (String lang : langInput.split(",")) {
                    String trimmedLang = lang.trim();
                    if (!trimmedLang.isEmpty()) {
                        tempLanguages.add(trimmedLang);
                    }
                }
                if (tempLanguages.isEmpty()) {
                    System.out.println("Error: At least one programming language must be provided!");
                } else {
                    languages = tempLanguages;
                }
            }
        }

        // Get and validate Salary
        int salary = 0;
        while (salary == 0) {
            System.out.print("Salary (USD): ");
            String salaryInput = scanner.nextLine().trim();
            
            if (salaryInput.isEmpty()) {
                System.out.println("Error: Salary cannot be empty!");
            } else {
                try {
                    int tempSalary = Integer.parseInt(salaryInput);
                    if (tempSalary < 1000) {
                        System.out.println("Error: Salary must be at least 1000 USD!");
                    } else {
                        salary = tempSalary;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Salary must be a valid number!");
                }
            }
        }

        // All validations passed, create and add developer
        Developer dev = new Developer(devId, fullName, languages, salary);
        if (controller.addDeveloper(dev)) {
            System.out.println("Developer added successfully!");
        } else {
            System.out.println("Error: Failed to add developer!");
        }
    }

    // View all developers - UI
    public void viewAllDevelopers() {
        List<Developer> devs = controller.getAllDevelopers();
        displayDevelopers(devs);
    }

    // Find developer by ID - UI
    public void findDeveloperById() {
        System.out.print("Enter Developer ID: ");
        String devId = scanner.nextLine().trim();

        Developer dev = controller.findDeveloperById(devId);
        if (dev != null) {
            displayDeveloper(dev);
        } else {
            System.out.println("Developer not found!");
        }
    }

    // Update developer salary - UI
    public void updateDeveloperSalary() {
        // Get and validate Developer ID
        String devId = null;
        while (devId == null) {
            System.out.print("Enter Developer ID: ");
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Error: Developer ID cannot be empty!");
            } else if (input.length() != 6) {
                System.out.println("Error: Developer ID must be exactly 6 characters (DEV followed by 3 digits)!");
            } else if (!input.matches("DEV\\d{3}")) {
                System.out.println("Error: Invalid Developer ID format. Must be DEV followed by 3 digits (e.g., DEV001)!");
            } else {
                devId = input;
            }
        }

        int newSalary = getIntInput(scanner, "Enter new salary: ");

        if (controller.updateDeveloperSalary(devId, newSalary)) {
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Error: Developer not found or invalid salary!");
        }
    }

    // Remove developer - UI
    public void removeDeveloper(List<Project> projects) {
        System.out.print("Enter Developer ID to remove: ");
        String devId = scanner.nextLine().trim();

        // Check if developer exists first
        Developer dev = controller.findDeveloperById(devId);
        if (dev == null) {
            System.out.println("Error: Developer not found!");
            return;
        }

        // Display developer details and ask for confirmation
        displayDeveloper(dev);
        System.out.print("Are you sure you want to delete this developer? (y/n): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (!confirmation.equals("y") && !confirmation.equals("yes")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        if (controller.removeDeveloper(devId, projects)) {
            System.out.println("Developer removed successfully!");
        } else {
            System.out.println("Error: Developer has associated projects and cannot be deleted!");
        }
    }

    // View developers by language - UI
    public void viewDevelopersByLanguage() {
        System.out.print("Enter programming language: ");
        String language = scanner.nextLine().trim();

        List<Developer> devs = controller.getDevelopersByLanguage(language);
        displayDevelopersByLanguage(devs, language);
    }

    // View developers sorted by salary - UI
    public void viewDevelopersSortedBySalary() {
        List<Developer> devs = controller.getSortedBySalary();
        displayDevelopersSortedBySalary(devs);
    }

    // Utility method to get integer input
    private int getIntInput(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
}
