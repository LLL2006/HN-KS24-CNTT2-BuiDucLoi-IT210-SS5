package com.restaurant.demo1.service;


import com.restaurant.demo1.model.Project;
import com.restaurant.demo1.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public List<Project> getAllProjects() {
        return repository.findAll();
    }

    public Project getProjectById(String id) {
        return repository.findById(id);
    }
}
