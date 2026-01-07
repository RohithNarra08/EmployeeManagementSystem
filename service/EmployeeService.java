package com.service;

import java.util.List;

import com.model.Employee;

public interface EmployeeService {
List<Employee>getAllEmployees();
public Employee getEmployee(int eno);
public void addEmployee(Employee employee);
public void updateEmployee(Employee employee);
public void deleteEmployee(int eno);
}
