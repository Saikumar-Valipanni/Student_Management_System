package com.codegnan.sm_crud.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.codegnan.sm_crud.DTO.StudentDTO;
import com.codegnan.sm_crud.Entity.Student;
import com.codegnan.sm_crud.Service.StudentService;

import jakarta.validation.Valid;

@Controller
public class StudentController {
	private StudentService service;

	public StudentController(StudentService service) {
		super();
		this.service = service;
	}

	@GetMapping("/")
	public String form(Model model) {
		model.addAttribute("student", new StudentDTO());
		return "form";
	}
	@PostMapping("/save")
	public String save(@Valid @ModelAttribute("student") StudentDTO dto, BindingResult result) {
		if (result.hasErrors()) {
			return "form";
		}
		service.saveStudent(dto);
		return "redirect:/students";
	}
	@GetMapping("/students")
	public String list(Model model) {
		model.addAttribute("students", service.getAllStudents());
		return "list";
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Long id,Model model) {
		Student s=service.getStudentById(id);
		
		StudentDTO dto=new StudentDTO();
		dto.setId(s.getId());
		dto.setName(s.getName());
		dto.setAge(s.getAge());
		model.addAttribute("student", dto);
		return "form";
	}
	
	@GetMapping("/delete")
	public String deletePage() {
		return "delete";
	}
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {
	   service.deleteStudentById(id);
	    return "redirect:/students";
	}

}
