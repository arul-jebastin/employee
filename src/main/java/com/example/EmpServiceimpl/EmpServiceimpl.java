package com.example.EmpServiceimpl;

import com.example.EmpService.EmpService;
import com.example.employee.employee;
import com.example.repository.repository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpServiceimpl implements EmpService {

    @Autowired
    private repository employeeRepository;

    @Override
    public ArrayList<employee> findAllEmployee() {
        List<employee> employees = employeeRepository.findAll();
        return new ArrayList<>(employees);
    }

    @Override
    public employee findAllEmployeeByID(long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public employee addEmployee(employee emp) {
        return employeeRepository.save(emp);
    }

    @Override
    public void deleteAllData() {
        employeeRepository.deleteAll();
        employeeRepository.resetAutoIncrement();
    }
}