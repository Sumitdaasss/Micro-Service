package com.Sumit.employee_service.client;

import com.Sumit.employee_service.model.Employee;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange("/employee")
public interface EmployeeClient {

    @GetExchange("/department/{departmentId}")
    List<Employee> findByDepartment(
            @PathVariable Long departmentId
    );
}
