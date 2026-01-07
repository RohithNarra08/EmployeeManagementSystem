package com.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.factory.ConnectionFactory;
import com.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public List<Employee> findAll() {
		List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee2";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("eno"),
                        rs.getString("ename"),
                        rs.getFloat("esal"),
                        rs.getString("eaddr")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;

	}

	@Override
	public Employee findById(int eno) {
		String sql = "SELECT * FROM employee2 WHERE eno=?";
        Employee employees = null;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eno);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                employees = new Employee(
                        rs.getInt("eno"),
                        rs.getString("ename"),
                        rs.getFloat("esal"),
                        rs.getString("eaddr"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employees;

	}

	@Override
	public void save(Employee employee) {
		String sql = "INSERT INTO employee2(ename,esal,eaddr) VALUES(?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEname());
            ps.setFloat(2, employee.getEsal());
            ps.setString(3, employee.getEaddr());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
		
	}

	@Override
	public void update(Employee employee) {
		String sql = "UPDATE employee2 SET ename=?, esal=?, eaddr=? WHERE eno=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEname());
            ps.setFloat(2, employee.getEsal());
            ps.setString(3, employee.getEaddr());
            ps.setInt(4, employee.getEno());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
		
	}


	@Override
	public void delete(int eno) {
		String sql = "DELETE FROM employee2 WHERE eno=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,eno);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        
        }
	}
 }
