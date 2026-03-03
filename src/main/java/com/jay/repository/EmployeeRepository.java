package com.jay.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.jay.entity.EmployeeEntity;
import java.util.List;



public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {


}
