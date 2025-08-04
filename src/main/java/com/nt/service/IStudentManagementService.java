package com.nt.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nt.model.Student;

public interface IStudentManagementService {
public List<Student> fetchAllStudents();

public String fetchResult(Student s);

public String RegisterStudent(Student s);

public Student getStudentByNo(int no);

public String UpdateStudent(Student s);

public String DeleteStudent(int s);

public List<String> showAllDepts();

public boolean isDeptNameInRejectList(String dname);
                                    //here we have to  take the parameter as pageable
public Page<Student> getStudentsReportDataByPage(Pageable pageable);
}
