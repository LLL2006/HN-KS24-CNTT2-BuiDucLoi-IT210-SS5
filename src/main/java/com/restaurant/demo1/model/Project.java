package com.restaurant.demo1.model;

import java.time.LocalDate;

public class Project {
    private String projectId;
    private String projectName;
    private String description;
    private String director;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalMembers;

    public Project() { }

    public Project(String projectId, String projectName, String description,
                   String director, LocalDate startDate,
                   LocalDate endDate, int totalMembers) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.description = description;
        this.director = director;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalMembers = totalMembers;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getTotalMembers() {
        return totalMembers;
    }

    public void setTotalMembers(int totalMembers) {
        this.totalMembers = totalMembers;
    }
}