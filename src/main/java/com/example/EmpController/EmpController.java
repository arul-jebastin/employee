package com.example.EmpController;

import com.example.EmpService.EmpService;
import com.example.employee.employee;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class EmpController {

    @Autowired
    private EmpService empService;

    @PostMapping("/add")
    public employee addEmployee(@RequestBody employee emp) {
        return empService.addEmployee(emp);
    }

    @GetMapping("/employees")
    public ArrayList<employee> getAllEmployees() {
        return empService.findAllEmployee();
    }

    @GetMapping("/employee/{id}")
    public employee getEmployeeById(@PathVariable long id) {
        return empService.findAllEmployeeByID(id);
    }

    @DeleteMapping("/deleteAll")
    public String deleteAllEmployees() {
        empService.deleteAllData();
        return "All employee records deleted.";
    }
}