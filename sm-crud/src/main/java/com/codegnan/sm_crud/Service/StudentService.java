package com.codegnan.sm_crud.Service;

import java.util.List;

import com.codegnan.sm_crud.DTO.StudentDTO;
import com.codegnan.sm_crud.Entity.Student;

public interface StudentService {
	public void saveStudent(StudentDTO dto);

	List<Student> getAllStudents();

	Student getStudentById(Long id);

	void deleteStudentById(Long id);

}
