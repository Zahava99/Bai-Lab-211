package com.mycompany.lab3.views;

import com.mycompany.lab3.controllers.DeveloperController;
import com.mycompany.lab3.controllers.ProjectController;
import com.mycompany.lab3.model.Developer;
import com.mycompany.lab3.model.Project;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProjectView {
    private ProjectController controller;
    private Scanner scanner;

    public ProjectView(ProjectController controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    // Display all projects
    public void displayProjects(List<Project> projects) {
        if (projects.isEmpty()) {
            System.out.println("No projects found.");
            return;
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("                           PROJECT LIST");
        System.out.println("=".repeat(90));
        System.out.printf("%-12s %-10s %-30s %-12s %-15s%n", 
            "Project ID", "Dev ID", "Project Name", "Duration", "Start Date");
        System.out.println("-".repeat(90));

        for (Project proj : projects) {
            System.out.printf("%-12s %-10s %-30s %8d months %15s%n",
                proj.getProjectId(),
                proj.getDevId(),
                proj.getProjectName(),
                proj.getDurationMonths(),
                proj.getFormattedStartDate());
        }
        System.out.println("=".repeat(90));
        System.out.println("Total projects: " + projects.size());
        System.out.println();
    }

    // Display projects grouped by developer
    public void displayProjectsGroupedByDeveloper(Map<String, List<Project>> groupedProjects,
                                                         List<Developer> developers) {
        if (groupedProjects.isEmpty()) {
            System.out.println("No projects found.");
            return;
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("                    PROJECTS GROUPED BY DEVELOPER");
        System.out.println("=".repeat(90));

        for (Developer dev : developers) {
            String devId = dev.getDevId();
            List<Project> devProjects = groupedProjects.get(devId);

            System.out.println("\n[" + devId + "] " + dev.getFullName());
            System.out.println("-".repeat(90));

            if (devProjects == null || devProjects.isEmpty()) {
                System.out.println("  No projects assigned.");
            } else {
                System.out.printf("  %-12s %-35s %-12s %-15s%n", 
                    "Project ID", "Project Name", "Duration", "Start Date");
                System.out.println("  " + "-".repeat(86));

                for (Project proj : devProjects) {
                    System.out.printf("  %-12s %-35s %8d months %15s%n",
                        proj.getProjectId(),
                        proj.getProjectName(),
                        proj.getDurationMonths(),
                        proj.getFormattedStartDate());
                }
            }
        }
        System.out.println("\n" + "=".repeat(90));
        System.out.println();
    }

    // Display total experience for a developer
    public void displayTotalExperience(Developer dev, int totalMonths) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                DEVELOPER EXPERIENCE");
        System.out.println("=".repeat(60));
        System.out.println("Developer ID       : " + dev.getDevId());
        System.out.println("Full Name          : " + dev.getFullName());
        System.out.println("Total Experience   : " + totalMonths + " months");
        System.out.println("=".repeat(60));
        System.out.println();
    }
    // Add a new project - UI 
    public void addProject(DeveloperController devController) {
        System.out.println("\n--- Add New Project ---");
        
        String projectId;
        do {
            System.out.print("Project ID (e.g., PROJ001): ");
            projectId = scanner.nextLine().trim();
            
            if (projectId.isEmpty()) {
                System.out.println("Error: Project ID cannot be empty. Please try again.");
            } else if (controller.findProjectById(projectId) != null) {
                System.out.println("Error: Project ID already exists. Please use a different ID.");
                projectId = ""; // Reset to trigger loop continuation
            }
        } while (projectId.isEmpty());

        String devId;
        do {
            System.out.print("Developer ID: ");
            devId = scanner.nextLine().trim();
            
            if (devId.isEmpty()) {
                System.out.println("Error: Developer ID cannot be empty. Please try again.");
            } else if (!devController.developerExists(devId)) {
                System.out.println("Error: Developer ID does not exist in the system. Please try again.");
                devId = ""; // Reset to trigger loop continuation
            }
        } while (devId.isEmpty());

        String projectName;
        do {
            System.out.print("Project Name: ");
            projectName = scanner.nextLine().trim();
            
            if (projectName.isEmpty()) {
                System.out.println("Error: Project Name cannot be empty. Please try again.");
            }
        } while (projectName.isEmpty());

        int duration;
        do {
            duration = getIntInput(scanner, "Duration (months): ");
            
            if (duration < 1) {
                System.out.println("Error: Duration must be at least 1 month. Please try again.");
            }
        } while (duration < 1);

        LocalDate startDate;
        do {
            startDate = getDateInput(scanner, "Start Date (dd/MM/yyyy): ");
            
            if (startDate == null) {
                System.out.println("Error: Invalid date format. Please try again.");
            } else if (startDate.isBefore(LocalDate.now())) {
                System.out.println("Error: Start date cannot be in the past. Please try again.");
                startDate = null; // Reset to trigger loop continuation
            }
        } while (startDate == null);

        Project project = new Project(projectId, devId, projectName, duration, startDate);
        controller.addProject(project);
        System.out.println("Project added successfully!");
    }

    // View all projects - UI
    public void viewAllProjects() {
        List<Project> projectList = controller.getAllProjects();
        displayProjects(projectList);
    }

    // Find project by ID - UI
    public void findProjectById() {
        System.out.print("Enter Project ID: ");
        String projectId = scanner.nextLine().trim();

        Project project = controller.findProjectById(projectId);
        if (project != null) {
            System.out.println("\n" + project);
        } else {
            System.out.println("Project not found!");
        }
    }

    // Remove project - UI
    public void removeProject() {
        System.out.print("Enter Project ID to remove: ");
        String projectId = scanner.nextLine().trim();

        // Find the project first to show details
        Project project = controller.findProjectById(projectId);
        if (project == null) {
            System.out.println("Error: Project not found!");
            return;
        }

        // Display project details
        System.out.println("\nProject to be removed:");
        System.out.println(project);

        // Ask for confirmation
        System.out.print("\nAre you sure you want to remove this project? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("yes") || confirmation.equals("y")) {
            if (controller.removeProject(projectId)) {
                System.out.println("Project removed successfully!");
            } else {
                System.out.println("Error: Failed to remove project!");
            }
        } else {
            System.out.println("Project removal cancelled.");
        }
    }

    // View projects by developer - UI
    public void viewProjectsByDeveloper() {
        System.out.print("Enter Developer ID: ");
        String devId = scanner.nextLine().trim();

        List<Project> projectList = controller.getProjectsByDeveloperId(devId);
        if (projectList.isEmpty()) {
            System.out.println("No projects found for developer: " + devId);
            return;
        }

        System.out.println("\n--- Projects for Developer " + devId + " ---");
        for (Project project : projectList) {
            System.out.println(project);
        }

        // Show total experience
        int totalExperience = controller.calculateTotalExperience(devId);
        System.out.println("Total Experience: " + totalExperience + " months");
    }

    // View projects grouped by developer - UI
    public void viewProjectsGroupedByDeveloper() {
        Map<String, List<Project>> grouped = controller.getProjectsGroupedByDeveloper();
        if (grouped.isEmpty()) {
            System.out.println("No projects found.");
            return;
        }

        System.out.println("\n--- Projects Grouped by Developer ---");
        for (Map.Entry<String, List<Project>> entry : grouped.entrySet()) {
            String devId = entry.getKey();
            List<Project> projectList = entry.getValue();
            
            System.out.println("\nDeveloper: " + devId);
            for (Project project : projectList) {
                System.out.println("  " + project);
            }
            
            int totalExperience = controller.calculateTotalExperience(devId);
            System.out.println("  Total Experience: " + totalExperience + " months");
        }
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

    // Utility method to get date input
    private LocalDate getDateInput(Scanner scanner, String prompt) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            System.out.print(prompt);
            String dateStr = scanner.nextLine().trim();
            return LocalDate.parse(dateStr, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
