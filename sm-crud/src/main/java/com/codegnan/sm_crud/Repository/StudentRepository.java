package com.codegnan.sm_crud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.sm_crud.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
