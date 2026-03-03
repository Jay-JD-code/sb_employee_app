package com.jay.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jay.entity.EmployeeEntity;
import com.jay.model.EmployeeModel;
import com.jay.repository.EmployeeRepository;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

	@Autowired
	private EmployeeRepository repository;

	@Override
	public EmployeeModel addEmployees(List<EmployeeEntity> list) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public EmployeeEntity save(EmployeeEntity entity) {
		// TODO Auto-generated method stub
		return null;
	}
	



	
}
