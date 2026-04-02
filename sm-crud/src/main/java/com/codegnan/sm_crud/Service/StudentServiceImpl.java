package com.codegnan.sm_crud.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.sm_crud.DTO.StudentDTO;
import com.codegnan.sm_crud.Entity.Student;
import com.codegnan.sm_crud.Repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	private StudentRepository repo;

	public StudentServiceImpl(StudentRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public void saveStudent(StudentDTO dto) {
		Student s=new Student();
		s.setId(dto.getId());
		s.setName(dto.getName());
		s.setAge(dto.getAge());
		repo.save(s);
		
	}

	@Override
	public List<Student> getAllStudents() {
		
		return repo.findAll();
	}

	@Override
	public Student getStudentById(Long id) {
		return repo.findById(id).orElseThrow(()->new RuntimeException("Student not Found"));
		
	}

	@Override
	public void deleteStudentById(Long id) {
		repo.deleteById(id);
		
	}
	

}
