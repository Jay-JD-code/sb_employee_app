package com.jay.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.jay.entity.EmployeeEntity;
import com.jay.model.EmployeeModel;
import com.jay.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeModel createEmployee(EmployeeModel employeeModel) {

        
        if (employeeModel.getEmpId() == null) {
            throw new RuntimeException("Employee ID must be provided");
        }

       
        if (employeeRepository.existsById(employeeModel.getEmpId())) {
            throw new RuntimeException(
                    "Employee already exists with id: " + employeeModel.getEmpId());
        }

     
        EmployeeEntity entity =
                modelMapper.map(employeeModel, EmployeeEntity.class);

        EmployeeEntity saved = employeeRepository.save(entity);

        return modelMapper.map(saved, EmployeeModel.class);
    }

    @Override
    public List<EmployeeModel> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(emp -> modelMapper.map(emp, EmployeeModel.class))
                .toList();
    }

    @Override
    public EmployeeModel getEmployeeById(Integer id) {

        EmployeeEntity entity = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        return modelMapper.map(entity, EmployeeModel.class);
    }

    @Override
    public EmployeeModel updateEmployee(Integer id,
                                        EmployeeModel employeeModel) {

        EmployeeEntity entity = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        entity.setEmpName(employeeModel.getEmpName());
        entity.setEmpCity(employeeModel.getEmpCity());

        EmployeeEntity updated = employeeRepository.save(entity);

        return modelMapper.map(updated, EmployeeModel.class);
    }

    @Override
    public void deleteEmployee(Integer id) {

        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }

        employeeRepository.deleteById(id);
    }
}