package com.Sumit.department_service.controller;

import com.Sumit.department_service.model.Department;
import com.Sumit.department_service.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(DepartmentController.class);

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }

    // POST - Add Department
    @PostMapping
    public Department add(@RequestBody Department department) {
        LOGGER.info("Adding department: {}", department.getName());
        return repository.save(department);
    }

    // GET - Get All Departments
    @GetMapping
    public List<Department> findAll() {
        LOGGER.info("Fetching all departments");
        return repository.findAll();
    }

    // GET - Get Department by ID
    @GetMapping("/{id}")
    public Department findById(@PathVariable Long id) {
        LOGGER.info("Fetching department with id {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }
}
