/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab3.controllers;

/**
 *
 * @author MSI
 */
public class MenuController {
    private MainController mainController;

    public MenuController(MainController mainController) {
        this.mainController = mainController;
    }

    public void displayMainMenu() {
        System.out.println("\n========================================");
        System.out.println("    DEVELOPER & PROJECT MANAGEMENT");
        System.out.println("========================================");
        System.out.println("1. Developer Management");
        System.out.println("2. Project Management");
        System.out.println("3. Save Data");
        System.out.println("4. Load Data");
        System.out.println("5. Exit");
        System.out.println("========================================");
    }

    public void handleMainMenuChoice(int choice) {
        switch (choice) {
            case 1:
                developerMenu();
                break;
            case 2:
                projectMenu();
                break;
            case 3:
                mainController.saveData();
                break;
            case 4:
                mainController.loadData();
                break;
            case 5:
                // Exit will be handled in main loop
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    public void developerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Developer Management ---");
            System.out.println("1. Add Developer");
            System.out.println("2. View All Developers");
            System.out.println("3. Find Developer by ID");
            System.out.println("4. Update Developer Salary");
            System.out.println("5. Remove Developer");
            System.out.println("6. View Developers by Language");
            System.out.println("7. View Developers Sorted by Salary");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = mainController.getIntInput("");

            switch (choice) {
                case 1:
                    mainController.addDeveloper();
                    break;
                case 2:
                    mainController.viewAllDevelopers();
                    break;
                case 3:
                    mainController.findDeveloperById();
                    break;
                case 4:
                    mainController.updateDeveloperSalary();
                    break;
                case 5:
                    mainController.removeDeveloper();
                    break;
                case 6:
                    mainController.viewDevelopersByLanguage();
                    break;
                case 7:
                    mainController.viewDevelopersSortedBySalary();
                    break;
                case 8:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public void projectMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Project Management ---");
            System.out.println("1. Add Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Find Project by ID");
            System.out.println("4. Remove Project");
            System.out.println("5. View Projects by Developer");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = mainController.getIntInput("");

            switch (choice) {
                case 1:
                    mainController.addProject();
                    break;
                case 2:
                    mainController.viewAllProjects();
                    break;
                case 3:
                    mainController.findProjectById();
                    break;
                case 4:
                    mainController.removeProject();
                    break;
                case 5:
                    mainController.viewProjectsByDeveloper();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public boolean exitProgram() {
        mainController.checkUnsavedChanges();
        System.out.println("Goodbye!");
        return false;
    }
}