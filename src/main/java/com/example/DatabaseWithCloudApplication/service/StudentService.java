package com.example.DatabaseWithCloudApplication.service;

import com.example.DatabaseWithCloudApplication.bean.Employee;
import org.springframework.stereotype.Service;

import java.util.List;


public interface StudentService {
    public List<Employee> getEmployees();
    public Employee getEmployee(int id);
    public Employee createEmployee(Employee employee);
}
