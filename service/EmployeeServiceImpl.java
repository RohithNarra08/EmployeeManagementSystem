package com.service;

import java.util.List;

import com.Dao.EmployeeDao;
import com.Dao.EmployeeDaoImpl;
import com.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {
private EmployeeDao dao=new EmployeeDaoImpl();

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public Employee getEmployee(int eno) {
				return dao.findById(eno);
	}

	@Override
	public void addEmployee(Employee employee) {
		dao.save(employee);		
	}

	@Override
	public void updateEmployee(Employee employee) {
		dao.update(employee);
		
	}

	@Override
	public void deleteEmployee(int eno) {
		dao.delete(eno);		
	}

}
