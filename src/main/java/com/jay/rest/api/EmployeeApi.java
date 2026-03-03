package com.jay.rest.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jay.model.EmployeeModel;
import com.jay.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeApi {

    private final EmployeeService employeeService;

    public EmployeeApi(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<EmployeeModel> createEmployee(
            @RequestBody EmployeeModel employeeModel) {

        return ResponseEntity
                .status(201)
                .body(employeeService.createEmployee(employeeModel));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<EmployeeModel>> getAllEmployees() {

        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeModel> getEmployeeById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeModel> updateEmployee(
            @PathVariable Integer id,
            @RequestBody EmployeeModel employeeModel) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, employeeModel));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Integer id) {

        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}