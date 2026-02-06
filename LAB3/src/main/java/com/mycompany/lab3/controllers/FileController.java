/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab3.controllers;

/**
 *
 * @author MSI
 */
import com.mycompany.lab3.model.Developer;
import com.mycompany.lab3.model.Project;
import com.mycompany.lab3.utils.DateFormat;
import com.mycompany.lab3.utils.CurrencyFormat;
import java.io.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class FileController {
    private List<Developer> developers;
    private List<Project> projects;
    private static final DecimalFormat df = new DecimalFormat("#,###");

    public FileController(List<Developer> developers, List<Project> projects) {
        this.developers = developers;
        this.projects = projects;
    }

    public void saveData() {
        try {
            saveDevelopersToFile();
            saveProjectsToFile();
            System.out.println("Data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private void saveDevelopersToFile() throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter("src/main/resources/developers.txt"))) {
            for (Developer dev : developers) {
                writer.println(dev.toFileFormat());
            }
        }
    }

    private void saveProjectsToFile() throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter("src/main/resources/projects.txt"))) {
            for (Project proj : projects) {
                writer.println(proj.toFileFormat());
            }
        }
    }

    public void loadData() {
        loadDevelopersInstance();
        loadProjectsInstance();
        System.out.println("Loaded " + developers.size() + " developers, " + projects.size() + " projects");
    }

    private void loadDevelopersInstance() {
        File file = new File("src/main/resources/developers.txt");
        if (!file.exists()) {
            System.out.println("No developers.txt found - starting fresh");
            return;
        }

        developers.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Developer dev = parseDeveloperFromLine(line);
                    if (dev != null) {
                        developers.add(dev);
                    }
                }
            }
            System.out.println("Loaded " + developers.size() + " developers");
        } catch (IOException e) {
            System.out.println("Could not load developers: " + e.getMessage());
        }
    }

    private void loadProjectsInstance() {
        File file = new File("src/main/resources/projects.txt");
        if (!file.exists()) {
            System.out.println("No projects.txt found");
            return;
        }

        projects.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Project proj = parseProjectFromLine(line);
                    if (proj != null) {
                        projects.add(proj);
                    }
                }
            }
            System.out.println("Loaded " + projects.size() + " projects");
        } catch (IOException e) {
            System.out.println("Could not load projects: " + e.getMessage());
        }
    }

    private Developer parseDeveloperFromLine(String line) {
        try {
            // Format: DEV001, Nguyen Van A, [Java, C++], 5000
            
            // Find the first comma (after dev ID)
            int firstComma = line.indexOf(", ");
            if (firstComma == -1) return null;
            
            String devId = line.substring(0, firstComma).trim();
            
            // Find the opening bracket for languages
            int bracketStart = line.indexOf("[");
            if (bracketStart == -1) return null;
            
            String fullName = line.substring(firstComma + 2, bracketStart).trim();
            if (fullName.endsWith(",")) {
                fullName = fullName.substring(0, fullName.length() - 1).trim();
            }
            
            // Find the closing bracket
            int bracketEnd = line.indexOf("]");
            if (bracketEnd == -1) return null;
            
            String langStr = line.substring(bracketStart + 1, bracketEnd).trim();
            
            // Get salary (everything after the closing bracket and comma)
            String salaryStr = line.substring(bracketEnd + 1).trim();
            if (salaryStr.startsWith(",")) {
                salaryStr = salaryStr.substring(1).trim();
            }
            
            List<String> languages = new ArrayList<>();
            if (!langStr.isEmpty()) {
                String[] langArray = langStr.split(",");
                for (String lang : langArray) {
                    String trimmedLang = lang.trim();
                    if (!trimmedLang.isEmpty()) {
                        languages.add(trimmedLang);
                    }
                }
            }
            
            int salary = Integer.parseInt(salaryStr);
            
            return new Developer(devId, fullName, languages, salary);
        } catch (Exception e) {
            System.out.println("Error parsing developer line: " + line + " - " + e.getMessage());
            return null;
        }
    }

    private Project parseProjectFromLine(String line) {
        try {
            // Format: PROJ01, DEV001, E-Commerce Platform, 12, 01/01/2026
            String[] parts = line.split(", ");
            if (parts.length < 5) return null;

            String projectId = parts[0].trim();
            String devId = parts[1].trim();
            String projectName = parts[2].trim();
            int duration = Integer.parseInt(parts[3].trim());
            LocalDate startDate = DateFormat.parseDate(parts[4].trim());
            
            return new Project(projectId, devId, projectName, duration, startDate);
        } catch (Exception e) {
            System.out.println("Error parsing project line: " + line + " - " + e.getMessage());
            return null;
        }
    }

    public void displayLists() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- DISPLAY LISTS ---");
        System.out.println("1. Display Developers (sorted by ID)");
        System.out.println("2. Display Projects (sorted by start date)");
        System.out.print("Choose (1 or 2): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            displayDevelopers();
        } else if (choice == 2) {
            displayProjects();
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private void displayDevelopers() {
        if (developers.isEmpty()) {
            System.out.println("Does not have any developer information.");
            return;
        }

        // Sort by ID
        List<Developer> sortedDevelopers = new ArrayList<>(developers);
        sortedDevelopers.sort((d1, d2) -> d1.getDevId().compareTo(d2.getDevId()));

        System.out.println("\nDevelopers information");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Dev ID\tFull Name\t\tProgramming Languages\t\tSalary");
        System.out.println("--------------------------------------------------------------------------------");

        for (Developer d : sortedDevelopers) {
            System.out.printf("%s\t%-20s\t%-30s\t%s%n",
                    d.getDevId(), d.getFullName(), d.getLanguagesAsString(),
                    CurrencyFormat.formatUSD(d.getSalary()));
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    private void displayProjects() {
        if (projects.isEmpty()) {
            System.out.println("No data in the system.");
            return;
        }

        // Sort by start date
        List<Project> sortedProjects = new ArrayList<>(projects);
        sortedProjects.sort((p1, p2) -> p1.getStartDate().compareTo(p2.getStartDate()));

        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-25s %-8s %12s%n",
                "Project ID", "Dev ID", "Project Name", "Duration", "Start Date");
        System.out.println("--------------------------------------------------------------------------------");

        for (Project p : sortedProjects) {
            Developer developer = findDeveloper(p.getDevId());
            String developerName = developer != null ? developer.getFullName() : "N/A";

            System.out.printf("%-10s %-10s %-25s %8d months %12s%n",
                    p.getProjectId(), p.getDevId(), p.getProjectName(),
                    p.getDurationMonths(), p.getFormattedStartDate());
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    private Developer findDeveloper(String devId) {
        for (Developer d : developers) {
            if (d.getDevId().equals(devId)) {
                return d;
            }
        }
        return null;
    }

    // Static methods for MainController
    public static List<Developer> loadDevelopers() {
        List<Developer> developers = new ArrayList<>();
        File file = new File("src/main/resources/developers.txt");
        if (!file.exists()) {
            return developers; // Return empty list if file doesn't exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Developer dev = parseDeveloperFromLineStatic(line);
                    if (dev != null) {
                        developers.add(dev);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load developers: " + e.getMessage());
        }
        return developers;
    }

    public static List<Project> loadProjects() {
        List<Project> projects = new ArrayList<>();
        File file = new File("src/main/resources/projects.txt");
        if (!file.exists()) {
            return projects; // Return empty list if file doesn't exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Project proj = parseProjectFromLineStatic(line);
                    if (proj != null) {
                        projects.add(proj);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load projects: " + e.getMessage());
        }
        return projects;
    }

    private static Developer parseDeveloperFromLineStatic(String line) {
        try {
            // Format: DEV001, Nguyen Van A, [Java, C++], 5000
            
            // Find the first comma (after dev ID)
            int firstComma = line.indexOf(", ");
            if (firstComma == -1) return null;
            
            String devId = line.substring(0, firstComma).trim();
            
            // Find the opening bracket for languages
            int bracketStart = line.indexOf("[");
            if (bracketStart == -1) return null;
            
            String fullName = line.substring(firstComma + 2, bracketStart).trim();
            if (fullName.endsWith(",")) {
                fullName = fullName.substring(0, fullName.length() - 1).trim();
            }
            
            // Find the closing bracket
            int bracketEnd = line.indexOf("]");
            if (bracketEnd == -1) return null;
            
            String langStr = line.substring(bracketStart + 1, bracketEnd).trim();
            
            // Get salary (everything after the closing bracket and comma)
            String salaryStr = line.substring(bracketEnd + 1).trim();
            if (salaryStr.startsWith(",")) {
                salaryStr = salaryStr.substring(1).trim();
            }
            
            List<String> languages = new ArrayList<>();
            if (!langStr.isEmpty()) {
                String[] langArray = langStr.split(",");
                for (String lang : langArray) {
                    String trimmedLang = lang.trim();
                    if (!trimmedLang.isEmpty()) {
                        languages.add(trimmedLang);
                    }
                }
            }
            
            int salary = Integer.parseInt(salaryStr);
            
            return new Developer(devId, fullName, languages, salary);
        } catch (Exception e) {
            System.out.println("Error parsing developer line: " + line + " - " + e.getMessage());
            return null;
        }
    }

    private static Project parseProjectFromLineStatic(String line) {
        try {
            // Format: PROJ01, DEV001, E-Commerce Platform, 12, 01/01/2026
            String[] parts = line.split(", ");
            if (parts.length < 5) return null;

            String projectId = parts[0].trim();
            String devId = parts[1].trim();
            String projectName = parts[2].trim();
            int duration = Integer.parseInt(parts[3].trim());
            LocalDate startDate = DateFormat.parseDate(parts[4].trim());
            
            return new Project(projectId, devId, projectName, duration, startDate);
        } catch (Exception e) {
            System.out.println("Error parsing project line: " + line + " - " + e.getMessage());
            return null;
        }
    }

    public static boolean saveAllData(List<Developer> developers, List<Project> projects) {
        try {
            // Save developers
            try (PrintWriter writer = new PrintWriter(new FileWriter("src/main/resources/developers.txt"))) {
                for (Developer dev : developers) {
                    writer.println(dev.toFileFormat());
                }
            }
            
            // Save projects
            try (PrintWriter writer = new PrintWriter(new FileWriter("src/main/resources/projects.txt"))) {
                for (Project proj : projects) {
                    writer.println(proj.toFileFormat());
                }
            }
            
            return true;
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
            return false;
        }
    }
}