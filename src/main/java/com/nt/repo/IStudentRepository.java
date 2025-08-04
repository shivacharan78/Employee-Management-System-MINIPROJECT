package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.model.Student;
//JpaRepository is extending from PagingAndSorting repository,JpaRepository is the sub interface
public interface IStudentRepository extends JpaRepository<Student, Integer> {

}
