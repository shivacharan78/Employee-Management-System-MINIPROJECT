package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.model.Student;
import com.nt.service.IStudentManagementService;
import com.nt.validator.StudentValidator;

import jakarta.servlet.http.HttpSession;

@Controller("stuController")
public class StudentOperationsController {


	@Autowired
	private IStudentManagementService studService;
	
	@Autowired
	private StudentValidator studValidator;

	
	@GetMapping("/")
	public  String showHome() {
		return "welcome";
	}
	
	@GetMapping("/report")
	public String showReport(Map<String,Object> map) {
          //use service
		  List<Student> students = studService.fetchAllStudents();
		 
		  //Keep the result in model attribute
		  map.put("studInfo", students);
		  
		  //return LVN
		  return "show_report";
		  
	}
	
	@GetMapping("/register")    //here we will get the empty Student entity form data & if you have any intialized data then also it will be sent to the form page.
	public String studentRegister(@ModelAttribute("stu") Student st) {
		return "student_register_form";
	}
	
//	@PostMapping("/register")//gives Double posting or Duplicate form submission
//	public String processRegisterStudentFormPAge(Map<String,Object> map,@ModelAttribute("stu") Student st) {
//		//use service
//		String msg = studService.RegisterStudent(st);//here we will save the data 
//		
//		List<Student> allStudents = studService.fetchAllStudents();
//		//keep the results in model attribute
//		map.put("resultMsg", msg);//this model attribute is not visible to another handler method
//		map.put("studInfo", allStudents);
//		return "show_report";
//	}
	
//flash attribute appear only one time when the record is inserted,when you refresh the report you won't get the shared attribute message.
	
//	@PostMapping("/register")//PRG pattern ->solves double posting problem + flash attribute (RedirectAttributes)
////	RedirectAttributes is a special shared memory,the data placed in shared memory visible in source handler method and destination handler method.
////the destination handler method that executes after redirection.,if they are visible here they are visible in the view component ,after visible to the browser also.
//	public String processRegisterStudentFormPAge(RedirectAttributes attrs,@ModelAttribute("stu") Student st) {
//		//use service
//		String msg = studService.RegisterStudent(st);//here we will save the data 
//		
//		//keep the results in 
//        attrs.addFlashAttribute("resultMsg",msg);
//		return "redirect:report";
//	}
	
	
	//here PostMapping() which  executes for form submission

	@PostMapping("/register")//PRG pattern ->solves double posting problem + session
	
//if you want to make your data visible across multiple request specific to a browser we need to take the support of session attribute.
//it will visible to a whole session and specific to a browser.
	public String processRegisterStudentFormPAge(HttpSession ses,@ModelAttribute("stu") Student st,BindingResult errors) {//BindingResult is the class implementing Errors interface
		//here the BindingResult errors are holding all the fields,we can access it in the jsp file errors using by providing the path.
		//use the validator
//		if(studValidator.supports(getClass())){//it is just a double confirmation//supports(-) method of validator class checks whether expecting model class come or not.if not come validate() method will not execute.
		
		//before call valiadator.validate() check wheather vflag1 values is 'yes' or 'no'
//		if yes ignore executing validate() then js is enabled,if no start executing validate() then there is no js is enabled.
		//enable server  side form validation when client side form validations are not done.
   if(st.getVflag1().equalsIgnoreCase("no")) {//no means no js is enabled that means client side validations are not there.
	System.out.println("Server-Side form validations");
		if (studValidator.supports(Student.class)) {
			//getting the errors logic here from the StudentValidators class
			
			//use Validator
			studValidator.validate(st, errors);//here we are calling //all errors in the StudentValidator class will come here
			
			if(errors.hasErrors()){//if there are validation errors
				return "student_register_form";
			}
		}
   }	
		//use service
		String msg = studService.RegisterStudent(st);//here we will save the data 
		
		//keep the results in 
        ses.setAttribute("resultMsg",msg);
		return "redirect:report";
	}
	
	
	@GetMapping("/edit")//the data which is linked with the hyperlink is coming here through "sno" inside @RequestParam
	public String showEditFormPage(@RequestParam("sno") int no,
			@ModelAttribute("stu") Student st)//here an empty Student data is created with default values,because we got the request from hyperlink,not from form ,if it is form then the data present in the form will be passed here directly. 
	{
		
     //here we have to add the data to the Student Model class,now Student Model class is empty.
		
		//use service
		Student student = studService.getStudentByNo(no);
		//keep student data to the Model class obj stud
		//we can do it with the spring supplied method
		
		BeanUtils.copyProperties(student, st);//it is very useful to copy the data from 2 objs of same class 
				return "student_edit_form";//here the LVN is going with the @GetMapping("/edit") ,edit request path,it will the comeback with the form data to @PostMapping("/edit")
		
	}
	
	
	@PostMapping("/edit")
	public String processEditFormPage(RedirectAttributes attr,@ModelAttribute("stu") Student st,BindingResult errors) {//Binds form data (request parameters) to a model object automatically.
		
		
		if(st.getVflag1().equalsIgnoreCase("no")) {//no means no js is enabled that means client side validations are not there.
			System.out.println("Server-Side form validations");
//			Server-Side form validations
		//use the validator 
//		if(studValidator.supports(getClass())) { //bydefault you will get this,then no validations will be checked and also data will  be submitted automatically.
				if(studValidator.supports(Student.class)){//same like the StudentValidator class we have to check here, whether current model class taken or not,if not don't execute
		            //all the properties in the model class will come here when we submit the form. 
					//getting the errors logic here from the StudentValidators class
					studValidator.validate(st, errors);//here we are calling //all errors in the StudentValidator class will come here and whenEver we return "student_edit_form" all the 'errors' occurred over here will be sended there automatically by using <frm:errors path="sname"/> in the specific field or by using this <frm:errors path="*"/> all form validation errors will be displayed in the student_edit_form.jsp page 
  
					
					if(errors.hasErrors()){//if there are validation errors
						return "student_edit_form";
					}
				}
		}
		//if the upper validation is false then the updated data will be saved,without validation.
				
		//if no validation errors are there before invoking service method.
				
	   //application logic errors
//				st.getDname() data  is coming from the @ModelAttribute("stu") Student st;
				
//		if(studService.isDeptNameInRejectList(st.getDname())) {//Dname is a rejected list
//			errors.rejectValue("dname", "stud.dname.reject");
//			return "student_edit_form";
//		}
//		else if(studService.isDeptNameInRejectList(st.getDname())) {//Dname is a rejected list
//			errors.rejectValue("dname", "stud2.dname.reject");
//			return "student_edit_form";
//		}
				
				String dept = st.getDname();
//				You must check specifically which department is selected — and bind the correct error code.
				if ("ECE".equalsIgnoreCase(dept)) {
				    errors.rejectValue("dname", "stud.dname.reject");
				    return "student_edit_form";
				} else if ("CIVIL".equalsIgnoreCase(dept)) {
				    errors.rejectValue("dname", "stud2.dname.reject");
				    return "student_edit_form";
				}

				
		//use service
		String msg = studService.UpdateStudent(st);//the values which ever present in the @ModelAttribute("stub") is passed to the model entity class.
		
		//keep student data to the Model class obj stud
		//we can do it with the spring supplied method
//		BeanUtils.copyProperties(student,st);//this also work perfectly because ,we are sending updated data to the Student entity model class
		attr.addFlashAttribute("resultMsg",msg);//RedirectAttributes is a special shared memory,flash attribute appear only one time when the record is inserted,when you refresh the report you won't get the shared attribute message.
//instead of flash attribute ,(PRG pattern + Session attribute) we can also use HttpSession to make your data visible across multiple request specific to a browser we need to take the support of session attribute.

		return "redirect:report";
		
	}
	
	@GetMapping("/delete")   //here we will  get only single field , here in flash attribute after refresh it will be vanished due to  new request,because only one request will be done through it,if we  give multiple requests then shared memory inside it will be available only once 
	public String deleteStudentBySno(@RequestParam("sno") int no,RedirectAttributes attr) {
		//use service
		String msg = studService.DeleteStudent(no);
				
		attr.addFlashAttribute("resultMsg",msg);//(PRG pattern + flash attribute) is best
		
		return "redirect:report";
		
		
	}
	//method of reference data holding the dept names
	@ModelAttribute("dnameList")//this method will executed automatically during the form launch
	public List<String> showAllDeptNames(){
		//use service
		List<String> showAllDepts = studService.showAllDepts();
		
		return showAllDepts;
		
	}
	
	@GetMapping("/report_pagination")
	public String showReportByPagination(Map<String,Object> map,
			@PageableDefault(page = 0,size = 5,sort = "avg",direction = Direction.ASC) Pageable pageable){
		
		//get request page data
//here in the 'page' we will get the @PageableDefault data
		Page<Student> page = studService.getStudentsReportDataByPage(pageable);
		
		//keep the result in the model attribute
		map.put("pageData",page);
		//return logical view name
		return "show_report_pagination";
		
	}
}
