package com.restaurant.demo1.controller;


import com.restaurant.demo1.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/projects")
    public String listProjects(Model model) {
        model.addAttribute("projects", service.getAllProjects());
        return "projects";
    }

    @GetMapping("/projects/{id}")
    public String projectDetail(@PathVariable("id") String id, Model model) {
        model.addAttribute("project", service.getProjectById(id));
        return "project-detail";
    }

}