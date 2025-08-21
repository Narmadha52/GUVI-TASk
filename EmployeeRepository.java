package com.example.employeeapi.repository;
import com.example.employeeapi.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

    // <Employee, String>
// Employee = our model
// String = type of Employee ID
    public interface EmployeeRepository extends MongoRepository<Employee, String> {
    }

