package com.mycompany.lab3.controllers;

import com.mycompany.lab3.model.Developer;
import com.mycompany.lab3.model.Project;
import com.mycompany.lab3.views.DeveloperView;
import com.mycompany.lab3.views.ProjectView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainController {
    private DeveloperController devController;
    private ProjectController projController;
    private DeveloperView devView;
    private ProjectView projView;
    private Scanner scanner;

    public MainController() {
        this.scanner = new Scanner(System.in);
        this.devController = new DeveloperController();
        this.projController = new ProjectController();
        this.devView = new DeveloperView(devController, scanner);
        this.projView = new ProjectView(projController, scanner);
        
        // Load data at startup
        loadDataAtStartup();
    }

    private void loadDataAtStartup() {
        try {
            List<Developer> developers = FileController.loadDevelopers();
            devController.setDevelopers(developers);
            
            List<Project> projects = FileController.loadProjects();
            projController.setProjects(projects);
            
            if (!developers.isEmpty() || !projects.isEmpty()) {
                System.out.println("Loaded " + developers.size() + " developers and " + 
                                 projects.size() + " projects from files.");
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not load data at startup: " + e.getMessage());
        }
    }

    public DeveloperController getDevController() {
        return devController;
    }

    public ProjectController getProjController() {
        return projController;
    }

    // Developer operations - delegated to DeveloperView
    public void addDeveloper() {
        devView.addDeveloper();
    }

    public void viewAllDevelopers() {
        devView.viewAllDevelopers();
    }

    public void findDeveloperById() {
        devView.findDeveloperById();
    }

    public void updateDeveloperSalary() {
        devView.updateDeveloperSalary();
    }

    public void removeDeveloper() {
        devView.removeDeveloper(projController.getAllProjects());
    }

    public void viewDevelopersByLanguage() {
        devView.viewDevelopersByLanguage();
    }

    public void viewDevelopersSortedBySalary() {
        devView.viewDevelopersSortedBySalary();
    }

    // Project operations - delegated to ProjectView
    public void addProject() {
        projView.addProject(devController);
    }

    public void viewAllProjects() {
        projView.viewAllProjects();
    }

    public void findProjectById() {
        projView.findProjectById();
    }

    public void removeProject() {
        projView.removeProject();
    }

    public void viewProjectsByDeveloper() {
        projView.viewProjectsByDeveloper();
    }

    public void viewProjectsGroupedByDeveloper() {
        projView.viewProjectsGroupedByDeveloper();
    }

    // File operations
    public void saveData() {
        // Add confirmation prompt
        System.out.print("Do you want to save the data? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        
        if (!response.equals("y")) {
            System.out.println("Save operation cancelled.");
            return;
        }
        
        System.out.println("Saving data...");
        
        List<Developer> developers = devController.getAllDevelopers();
        List<Project> projects = projController.getAllProjects();
        
        if (FileController.saveAllData(developers, projects)) {
            devController.markAsSaved();
            projController.markAsSaved();
            System.out.println("Data saved successfully!");
        } else {
            System.out.println("Error: Failed to save data!");
        }
    }

    public void loadData() {
        System.out.println("Loading data...");
        
        // Check for unsaved changes first
        if (devController.hasUnsavedChanges() || projController.hasUnsavedChanges()) {
            System.out.print("You have unsaved changes. Loading will overwrite them. Continue? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (!response.equals("y")) {
                System.out.println("Load operation cancelled.");
                return;
            }
        }
        
        try {
            // Load developers
            List<Developer> developers = FileController.loadDevelopers();
            devController.setDevelopers(developers);
            System.out.println("Loaded " + developers.size() + " developers.");
            
            // Load projects
            List<Project> projects = FileController.loadProjects();
            projController.setProjects(projects);
            System.out.println("Loaded " + projects.size() + " projects.");
            
            System.out.println("Data loaded successfully!");
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    public void autoSave() {
        if (devController.hasUnsavedChanges() || projController.hasUnsavedChanges()) {
            List<Developer> developers = devController.getAllDevelopers();
            List<Project> projects = projController.getAllProjects();
            
            if (FileController.saveAllData(developers, projects)) {
                devController.markAsSaved();
                projController.markAsSaved();
                System.out.println("Auto-saved data successfully.");
            }
        }
    }

    public boolean checkUnsavedChanges() {
        if (devController.hasUnsavedChanges() || projController.hasUnsavedChanges()) {
            System.out.print("You have unsaved changes. Do you want to save before exiting? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y")) {
                saveData();
            }
            return true;
        }
        return false;
    }

    // Utility methods
    public int getIntInput(String prompt) {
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

    public LocalDate getDateInput(String prompt) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {
            try {
                System.out.print(prompt);
                String dateStr = scanner.nextLine().trim();
                return LocalDate.parse(dateStr, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format! Please use yyyy-MM-dd format.");
                return null;
            }
        }
    }

    public void closeScanner() {
        scanner.close();
    }
}