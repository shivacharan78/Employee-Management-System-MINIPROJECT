package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.nt.model.Student;
import com.nt.repo.IDeptRepository;
import com.nt.repo.IStudentRepository;
@Service("studService")
public class StudentManagementServiceImpl implements IStudentManagementService {

	@Autowired
	private IStudentRepository studRepo;
	@Autowired
	private IDeptRepository deptRepo;
	
	@Override
	public List<Student> fetchAllStudents() {
	    List<Student> students = studRepo.findAll();
	    for (Student s : students) {
	        String res = fetchResult(s);
	        s.setResult(res);
	        studRepo.save(s); //THIS persists the updated result
	    }
	    return students;
	}



	@Override
	public String fetchResult(Student s) {
	    Float avg = s.getAvg();
	    if (avg == null) {
	        return "No Marks Available";
	    }

	    String result;
	    if (avg > 75) {
	        result = "First Class with Distinction";
	    } else if (avg > 60) {
	        result = "First Class";
	    } else if (avg > 50) {
	        result = "Second Class";
	    } else {
	        result = "Third Class";
	    }
	    return result;
	}



	@Override
	public String RegisterStudent(Student s) {
		Integer sno = studRepo.save(s).getSno();
		return "Employee is Saved with id :: "+sno;
	}



	@Override
	public Student getStudentByNo(int no) {
		Student student = studRepo.getReferenceById(no);//if you are using getReferenceById then you have to enable hibernate lazy in the application.properties
		return student;
	}



	@Override
	public String UpdateStudent(Student s) {
        Optional<Student> opt = studRepo.findById(s.getSno());
        if(opt.isPresent()) {
        	studRepo.save(s);
        	return s.getSno()+" no Student is Updated.. ";
        }
		return s.getSno()+" no Student is not available for the Updation..";
	}



	@Override
	public String DeleteStudent(int s) {
		studRepo.deleteById(s);
		return "RollNo ::"+s+" , Student is deleted Successfully..";
	}



	@Override
	public List<String> showAllDepts() {
          //use Repo
		  List<String> deptNames = deptRepo.fetchAllDeptNames();
		  return deptNames;
	}

	@Override
	public boolean isDeptNameInRejectList(String dname) {
        if(dname.equalsIgnoreCase("ECE")) {
        	return true;
        }else if(dname.equalsIgnoreCase("CIVIL")){
        	return true;
        }else {
        	return false;
        }
	}

	@Override
	public Page<Student> getStudentsReportDataByPage(org.springframework.data.domain.Pageable pageable) {
        Page<Student> page = studRepo.findAll(pageable);
		return page;
	}


}
