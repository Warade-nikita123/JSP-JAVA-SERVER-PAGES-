package com.dao;

import java.util.List;

import com.model.Teacher;

public interface TeacherDAO {
	int insertTeacher(Teacher teacher);
	 List<Teacher> getAllTeachers();
	 int deleteTeacher(int id);
	 Teacher findTeacherById(int id);
	 int updateTeacher(Teacher teacher);

}
