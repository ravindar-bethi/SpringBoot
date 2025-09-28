package com.student.action.controller;

import com.student.action.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private List<Employee> employess = new ArrayList<>();

    @GetMapping
    public List<Employee> getAllEmployess(){
        return employess;
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee){
        employess.add(employee);
        return employee;
    }

    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id,@RequestBody Employee employee){
        employess.add(employee);
        return "Employee updated Successfully";
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id){
        employess.remove(id);
        return "Employee deleted Successfully";
    }
}
