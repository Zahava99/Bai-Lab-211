package com.mycompany.lab3.controllers;

import com.mycompany.lab3.model.Developer;
import com.mycompany.lab3.model.Project;
import com.mycompany.lab3.utils.Validator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProjectController {
    private List<Project> projects;
    private boolean hasUnsavedChanges;

    public ProjectController() {
        this.projects = new ArrayList<>();
        this.hasUnsavedChanges = false;
    }

    // Initialize with loaded projects
    public void setProjects(List<Project> projects) {
        this.projects = new ArrayList<>(projects);
        this.hasUnsavedChanges = false;
    }

    // Get all projects
    public List<Project> getAllProjects() {
        return new ArrayList<>(projects);
    }

    // Add a new project
    public boolean addProject(Project project) {
        // Check if project ID already exists
        if (findProjectById(project.getProjectId()) != null) {
            return false;
        }

        projects.add(project);
        hasUnsavedChanges = true;
        return true;
    }

    // Find project by ID
    public Project findProjectById(String projectId) {
        for (Project proj : projects) {
            if (proj.getProjectId().equals(projectId)) {
                return proj;
            }
        }
        return null;
    }

    // Get projects by developer ID
    public List<Project> getProjectsByDeveloperId(String devId) {
        List<Project> result = new ArrayList<>();
        for (Project proj : projects) {
            if (proj.getDevId().equals(devId)) {
                result.add(proj);
            }
        }
        return result;
    }

    // Get projects grouped by developer
    public Map<String, List<Project>> getProjectsGroupedByDeveloper() {
        Map<String, List<Project>> grouped = new HashMap<>();
        
        for (Project proj : projects) {
            String devId = proj.getDevId();
            if (!grouped.containsKey(devId)) {
                grouped.put(devId, new ArrayList<Project>());
            }
            grouped.get(devId).add(proj);
        }
        
        return grouped;
    }

    // Calculate total experience (total duration) for a developer
    public int calculateTotalExperience(String devId) {
        int totalMonths = 0;
        for (Project proj : projects) {
            if (proj.getDevId().equals(devId)) {
                totalMonths += proj.getDurationMonths();
            }
        }
        return totalMonths;
    }

    // Check if there are unsaved changes
    public boolean hasUnsavedChanges() {
        return hasUnsavedChanges;
    }

    // Mark changes as saved
    public void markAsSaved() {
        hasUnsavedChanges = false;
    }

    // Remove project by ID
    public boolean removeProject(String projectId) {
        Project project = findProjectById(projectId);
        if (project == null) {
            return false;
        }
        
        projects.remove(project);
        hasUnsavedChanges = true;
        return true;
    }

    // Validate project data
    public static String validateProject(String projectId, String devId, String projectName,
                                        int duration, LocalDate startDate, 
                                        DeveloperController devController) {
        if (!Validator.isValidProjectId(projectId)) {
            return "Project ID cannot be empty.";
        }

        if (!devController.developerExists(devId)) {
            return "Developer ID does not exist in the system.";
        }

        if (!Validator.isValidProjectName(projectName)) {
            return "Project Name cannot be empty.";
        }

        if (!Validator.isValidDuration(duration)) {
            return "Duration must be at least 1 month.";
        }

        if (!Validator.isValidStartDate(startDate)) {
            return "Start date must be in the future.";
        }

        return null; // Valid
    }

}
