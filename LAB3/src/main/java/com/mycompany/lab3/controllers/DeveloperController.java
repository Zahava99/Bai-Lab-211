package com.mycompany.lab3.controllers;

import com.mycompany.lab3.model.Developer;
import com.mycompany.lab3.model.Project;
import com.mycompany.lab3.utils.Validator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class DeveloperController {
    private List<Developer> developers;
    private boolean hasUnsavedChanges;

    public DeveloperController() {
        this.developers = new ArrayList<>();
        this.hasUnsavedChanges = false;
    }

    // Initialize with loaded developers
    public void setDevelopers(List<Developer> developers) {
        this.developers = new ArrayList<>(developers);
        this.hasUnsavedChanges = false;
    }

    // Get all developers
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developers);
    }

    // Add a new developer
    public boolean addDeveloper(Developer developer) {
        // Check if ID already exists
        if (findDeveloperById(developer.getDevId()) != null) {
            return false;
        }

        developers.add(developer);
        hasUnsavedChanges = true;
        return true;
    }

    // Find developer by ID
    public Developer findDeveloperById(String devId) {
        for (Developer dev : developers) {
            if (dev.getDevId().equals(devId)) {
                return dev;
            }
        }
        return null;
    }

    // Check if developer ID exists
    public boolean developerExists(String devId) {
        return findDeveloperById(devId) != null;
    }

    // Update developer salary
    public boolean updateDeveloperSalary(String devId, int newSalary) {
        Developer dev = findDeveloperById(devId);
        if (dev == null) {
            return false;
        }

        if (!Validator.isValidSalary(newSalary)) {
            return false;
        }

        dev.setSalary(newSalary);
        hasUnsavedChanges = true;
        return true;
    }

    // Get developers by programming language
    public List<Developer> getDevelopersByLanguage(String language) {
        List<Developer> result = new ArrayList<>();
        for (Developer dev : developers) {
            if (dev.knowsLanguage(language)) {
                result.add(dev);
            }
        }
        return result;
    }

    // Remove developer by ID
    public boolean removeDeveloper(String devId, List<Project> projects) {
        Developer dev = findDeveloperById(devId);
        if (dev == null) {
            return false;
        }

        // Check if developer has associated projects
        for (Project proj : projects) {
            if (proj.getDevId().equals(devId)) {
                return false; // Cannot delete - has projects
            }
        }

        developers.remove(dev);
        hasUnsavedChanges = true;
        return true;
    }

    // Sort developers by salary (ascending)
    public List<Developer> getSortedBySalary() {
        List<Developer> sorted = new ArrayList<>(developers);
        Collections.sort(sorted, new Comparator<Developer>() {
            @Override
            public int compare(Developer d1, Developer d2) {
                return Integer.compare(d1.getSalary(), d2.getSalary());
            }
        });
        return sorted;
    }

    // Check if there are unsaved changes
    public boolean hasUnsavedChanges() {
        return hasUnsavedChanges;
    }

    // Mark changes as saved
    public void markAsSaved() {
        hasUnsavedChanges = false;
    }

    // Validate developer data
    public static String validateDeveloper(String devId, String fullName, 
                                           List<String> languages, int salary) {
        if (!Validator.isValidDeveloperId(devId)) {
            return "Invalid Developer ID format. Must be DEV followed by 3 digits (e.g., DEV001).";
        }

        if (!Validator.isValidFullName(fullName)) {
            return "Invalid Full Name. Must contain at least two words.";
        }

        if (!Validator.isValidLanguageList(languages)) {
            return "Programming Languages cannot be empty.";
        }

        if (!Validator.isValidSalary(salary)) {
            return "Salary must be at least 1000 USD.";
        }

        return null; // Valid
    }

}
