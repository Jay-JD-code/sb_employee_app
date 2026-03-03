package com.jay.service;

import java.util.List;
import com.jay.model.EmployeeModel;

public interface EmployeeService {

    EmployeeModel createEmployee(EmployeeModel employeeModel);

    List<EmployeeModel> getAllEmployees();

    EmployeeModel getEmployeeById(Integer id);

    EmployeeModel updateEmployee(Integer id, EmployeeModel employeeModel);

    void deleteEmployee(Integer id);
}