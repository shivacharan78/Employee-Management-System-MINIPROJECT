package com.nt.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.model.Dept;


public interface IDeptRepository extends JpaRepository<Dept, Integer> {
	@Query("select dname from Dept")
	public List<String> fetchAllDeptNames();
}
