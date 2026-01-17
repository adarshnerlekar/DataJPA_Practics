package com.dataJpa02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dataJpa02.entity.Employee;
@Repository
public interface empRepository extends JpaRepository<Employee, Integer>{

}
