package com.Dao;

import java.util.List;

import com.model.Employee;

public interface EmployeeDao {
	public List<Employee> findAll();

	public Employee findById(int eno);

	public void save(Employee employee);

	public void update(Employee employee);

	public void delete(int eno);

}
