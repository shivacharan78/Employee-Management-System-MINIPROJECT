package com.nt.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.nt.model.Student;

@Component
public class StudentValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        // ✅ Correct: return true if this validator supports Student.class
    	System.out.println("StudentValidator.supports()");
        return Student.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
    	
    	System.out.println("StudentValidator.validate()");
        Student stu = (Student) target;

        // Student Name
        if (stu.getSname() == null || stu.getSname().trim().isEmpty()) {
            errors.rejectValue("sname", "stud.sname.required");
        } else if (stu.getSname().length() < 3 || stu.getSname().length() > 15) {
            errors.rejectValue("sname", "stud.sname.length");
        }

        // College Name
        if (stu.getSclgName() == null || stu.getSclgName().trim().isEmpty()) {
            errors.rejectValue("sclgName", "stud.sclgName.required");
        } else if (stu.getSclgName().length() < 3 || stu.getSclgName().length() > 15) {
            errors.rejectValue("sclgName", "stud.sclgName.length");
        }

        // Address
        if (stu.getSaddrs() == null || stu.getSaddrs().trim().isEmpty()) {
            errors.rejectValue("saddrs", "stud.saddrs.required");
        } else if (stu.getSaddrs().length() < 4 || stu.getSaddrs().length() > 15) {
            errors.rejectValue("saddrs", "stud.saddrs.length");
        }

        // Department Name
        if (stu.getDname() == null || stu.getDname().trim().isEmpty()) {
            errors.rejectValue("dname", "stud.dname.required");
        } else if (stu.getDname().length() < 2 || stu.getDname().length() > 15) {
            errors.rejectValue("dname", "stud.dname.length");
        }

        
//        #typeMisMatch Error
        if(!errors.hasFieldErrors("avg")) {//it is not on the entire obj only on the avg property//on avg already errors are there then don't execute this if condition,when exception comes why null will be there.
        // Average (Optional: add numeric checks if needed)
        if (stu.getAvg() == null) {
            errors.rejectValue("avg", "stud.avg.required");
        } else if (stu.getAvg() < 0 || stu.getAvg() > 100) {
            errors.rejectValue("avg", "stud.avg.range");
        }
        }
    }
}
