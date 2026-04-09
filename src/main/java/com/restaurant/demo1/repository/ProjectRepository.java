package com.restaurant.demo1.repository;


import com.restaurant.demo1.model.Project;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProjectRepository {

    private final List<Project> projects = new ArrayList<>();

    public ProjectRepository() {
        projects.add(new Project("P01", "Website bán hàng",
                "Xây dựng web thương mại điện tử",
                "Nguyễn Văn A",
                LocalDate.of(2024,1,1),
                LocalDate.of(2024,6,1),
                10));

        projects.add(new Project("P02", "App mobile",
                "Ứng dụng đặt đồ ăn",
                "Trần Văn B",
                LocalDate.of(2024,2,1),
                LocalDate.of(2024,7,1),
                8));

        projects.add(new Project("P03", "Hệ thống quản lý",
                "Quản lý sinh viên",
                "Lê Văn C",
                LocalDate.of(2024,3,1),
                LocalDate.of(2024,8,1),
                12));
    }

    public List<Project> findAll() {
        return projects;
    }

    public Project findById(String id) {
        return projects.stream()
                .filter(p -> p.getProjectId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
