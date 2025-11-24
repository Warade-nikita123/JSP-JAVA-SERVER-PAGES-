package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Teacher;
import com.utility.DBUtility;

public class TeacherDAOImpl implements TeacherDAO {

	public int insertTeacher(Teacher teacher) {
		int noOfRows = 0;
		String sql = "INSERT INTO TEACHER VALUES (?,?,?,?)";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, teacher.getTeacher_id());
			ps.setString(2, teacher.getTeacher_name());
			ps.setString(3, teacher.getSubject());
			ps.setDouble(4,teacher.getSalary());

			noOfRows = ps.executeUpdate();

		} catch (Exception e) {
			System.err.println("INSERT TEACHER" + e.getMessage());
		}
		return noOfRows;
	}

	public List<Teacher> getAllTeachers() {
		List<Teacher> teachersList = new ArrayList<Teacher>();
		String sql = "SELECT * FROM TEACHER";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Teacher teacher = new Teacher(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
				teachersList.add(teacher);
			}
		} catch (Exception e) {
			System.err.println("READ ALL TEACHERS" + e.getMessage());
		}
		return teachersList;
	}

	public int deleteTeacher(int id) {
		int noOfRows = 0;
		String sql = "DELETE FROM TEACHER WHERE teacher_id=?";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);

			noOfRows = ps.executeUpdate();

		} catch (Exception e) {
			System.err.println("DELETE TEACHER" + e.getMessage());
		}
		return noOfRows;
	}

	public Teacher findTeacherById(int id) {
		Teacher teacher = null;
		String sql = "SELECT * FROM TEACHER WHERE teacher_id=?";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				teacher = new Teacher(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
			}
		} catch (Exception e) {
			System.err.println("FIND TEACHER BY ID" + e.getMessage());
		}
		return teacher;
	}
	
	public int updateTeacher(Teacher teacher) {
		int noOfRows = 0;
		String sql = "UPDATE TEACHER SET teacher_name=?, subject=?, salary=? WHERE teacher_id =?";
		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			ps.setString(1, teacher.getTeacher_name());
			ps.setString(2, teacher.getSubject());
			ps.setDouble(3, teacher.getSalary());
			ps.setInt(4,teacher.getTeacher_id());

			noOfRows = ps.executeUpdate();

		} catch (Exception e) {
			System.err.println("UPDATE TEACHER" + e.getMessage());
		}
		return noOfRows;
	}

}
