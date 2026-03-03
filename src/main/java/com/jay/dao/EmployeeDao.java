package com.jay.dao;

import java.util.List;

import com.jay.entity.EmployeeEntity;
import com.jay.model.EmployeeModel;

public interface EmployeeDao {

	EmployeeModel addEmployees(List<EmployeeEntity> list);

	EmployeeEntity save(EmployeeEntity entity);

	

}