package com.example.DatabaseWithCloudApplication.controller;

import com.example.DatabaseWithCloudApplication.bean.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.DatabaseWithCloudApplication.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/all")
    public List<Employee> getEmployees(){
        return studentService.getEmployees();
    }
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable("id") int eid){
  return  studentService.getEmployee(eid);
    }
    @PostMapping("/employee")
    public Employee createEmployee(@RequestBody Employee emp){
        return studentService.createEmployee(emp);
    }
}
