package com.mycompany.lab3.model;

import java.util.ArrayList;
import java.util.List;

public class Developer {
    private String devId;
    private String fullName;
    private List<String> programmingLanguages;
    private int salary; // Monthly salary in USD

    public Developer(String devId, String fullName, List<String> programmingLanguages, int salary) {
        this.devId = devId;
        this.fullName = fullName;
        this.programmingLanguages = new ArrayList<>(programmingLanguages);
        this.salary = salary;
    }

    // Getters and Setters
    public String getDevId() {
        return devId;
    }

    public void setDevId(String devId) {
        this.devId = devId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<String> getProgrammingLanguages() {
        return new ArrayList<>(programmingLanguages);
    }

    public void setProgrammingLanguages(List<String> programmingLanguages) {
        this.programmingLanguages = new ArrayList<>(programmingLanguages);
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Check if developer knows a specific programming language
    public boolean knowsLanguage(String language) {
        for (String lang : programmingLanguages) {
            if (lang.trim().equalsIgnoreCase(language.trim())) {
                return true;
            }
        }
        return false;
    }

    // Get languages as a formatted string
    public String getLanguagesAsString() {
        return "[" + String.join(", ", programmingLanguages) + "]";
    }

    // Convert to file format string
    public String toFileFormat() {
        return devId + ", " + fullName + ", " + getLanguagesAsString() + ", " + salary;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-25s %-30s %10d", 
            devId, fullName, getLanguagesAsString(), salary);
    }
}
