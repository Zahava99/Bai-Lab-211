package com.mycompany.lab3.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Project {
    private String projectId;
    private String devId;
    private String projectName;
    private int durationMonths;
    private LocalDate startDate;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Project(String projectId, String devId, String projectName, int durationMonths, LocalDate startDate) {
        this.projectId = projectId;
        this.devId = devId;
        this.projectName = projectName;
        this.durationMonths = durationMonths;
        this.startDate = startDate;
    }

    // Getters and Setters
    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getDevId() {
        return devId;
    }

    public void setDevId(String devId) {
        this.devId = devId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    // Get formatted start date string
    public String getFormattedStartDate() {
        return startDate.format(DATE_FORMATTER);
    }

    // Convert to file format string
    public String toFileFormat() {
        return projectId + ", " + devId + ", " + projectName + ", " + 
               durationMonths + ", " + getFormattedStartDate();
    }

    @Override
    public String toString() {
        return String.format("%-10s %-25s %8d months %15s", 
            projectId, projectName, durationMonths, getFormattedStartDate());
    }
}
