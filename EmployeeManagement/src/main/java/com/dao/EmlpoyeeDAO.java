package com.dao;

import java.util.List;

import com.model.Employee;

public interface EmlpoyeeDAO {
	int insertEmployee(Employee employee);
	int updateEmployee(Employee employee);
	List<Employee> getAllEmployees() ;
	Employee findEmployeeById(int id) ;
	int deleteEmployee(int id);

}
