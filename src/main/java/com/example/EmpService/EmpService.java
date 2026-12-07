package com.example.EmpService;

import com.example.employee.employee;
import java.util.ArrayList;

public interface EmpService {

    ArrayList<employee> findAllEmployee();

    employee findAllEmployeeByID(long id);

    employee addEmployee(employee emp);

    void deleteAllData();
}