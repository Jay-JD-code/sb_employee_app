package com.jay.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee_entity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity {

    @Id
    private Integer empId;

    private String empName;

    private String empCity;
}