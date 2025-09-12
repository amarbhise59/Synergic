package com.nt.dao;

import javax.persistence.Id;

import org.springframework.data.repository.CrudRepository;

import com.nt.entity.Employee;

public interface EmployeeDao extends CrudRepository<Employee, Id>{
	
	void registerEmployee();

}
