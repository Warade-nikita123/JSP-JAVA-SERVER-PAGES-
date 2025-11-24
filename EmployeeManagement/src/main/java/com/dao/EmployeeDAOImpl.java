package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Employee;
import com.DBUtility.DBUtility;

public class EmployeeDAOImpl implements EmlpoyeeDAO {
	
	public int insertEmployee(Employee employee) {
		int noOfRows = 0;
		String sql = "INSERT INTO EMPLOYEE VALUES (?,?,?,?)";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, employee.getEmpid());
			ps.setString(2, employee.getEname());
			ps.setDouble(3, employee.getSalary());
			ps.setString(4, employee.getDept());
			noOfRows = ps.executeUpdate();
		} catch (Exception e) {
			System.err.println("INSERT EMPLOYEE " + e.getMessage());
		}
		return noOfRows;
	}

	
	public int updateEmployee(Employee employee) {
		int noOfRows = 0;
		String sql = "UPDATE EMPLOYEE SET ename=? , salary=?, dept=? WHERE empid=?";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			ps.setString(1, employee.getEname());
			ps.setDouble(2, employee.getSalary());
			ps.setString(3, employee.getDept());
			ps.setInt(4, employee.getEmpid());
			noOfRows = ps.executeUpdate();
		} catch (Exception e) {
			System.err.println("UPDATE EMPLOYEE " + e.getMessage());
		}

		return noOfRows;
	}

	public List<Employee> getAllEmployees() {
		List<Employee> employeeList = new ArrayList<Employee>();
		String sql = "SELECT * FROM EMPLOYEE";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Employee employee = new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3),rs.getString(4));
				employeeList.add(employee);
			}
		} catch (Exception e) {
			System.err.println("READ ALL EMPLOYEE " + e.getMessage());
		}
		return employeeList;
	}

	public Employee findEmployeeById(int id) {
		Employee employee = null;
		String sql = "SELECT * FROM EMPLOYEE WHERE empid=?";

		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				employee = new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3),rs.getString(4));
			}
		} catch (Exception e) {
			System.err.println("READ EMPLOYEE BY ID " + e.getMessage());
		}
		return employee;
	}

	
	public int deleteEmployee(int id) {
		int noOfRows = 0;
		String sql = "DELETE FROM EMPLOYEE WHERE empid=?";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			noOfRows = ps.executeUpdate();
		} catch (Exception e) {
			System.err.println("DELETE EMPLOYEE " + e.getMessage());
		}
		return noOfRows;
	}

}