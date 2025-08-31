package com.example.DatabaseWithCloudApplication.repository;

import com.example.DatabaseWithCloudApplication.bean.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Employee,Integer> {
}
