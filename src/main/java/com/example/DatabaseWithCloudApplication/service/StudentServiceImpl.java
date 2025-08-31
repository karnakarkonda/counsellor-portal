package com.example.DatabaseWithCloudApplication.service;

import com.example.DatabaseWithCloudApplication.bean.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.DatabaseWithCloudApplication.repository.StudentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepo studentRepo;

    @Override
    public List<Employee> getEmployees() {
        return studentRepo.findAll();
    }

    @Override
    public Employee getEmployee(int id) {
        return studentRepo.findById(id).get();
    }
   @Transactional
    @Override
    public Employee createEmployee(Employee employee) {
        return studentRepo.save(employee);
    }
}
