function validation(frm){
	
	/*alert("1");*/
	
	//empty the existing error messages
	document.getElementById("snameErr").innerHTML="";//i am trying to remove old messages
	document.getElementById("sclgNameErr").innerHTML="";//we will get access to that span tag
	document.getElementById("saddrsErr").innerHTML="";//innerHTML completely replaces spaan tag with new content.
	document.getElementById("avgErr").innerHTML="";
	document.getElementById("dnameErr").innerHTML="";
	
	
	//read the format data
	let name=frm.sname.value;
	let clgName=frm.sclgName.value;
	let addrs=frm.saddrs.value;
	let avg=frm.avg.value;
	let dname=frm.dname.value;
	
	
	//write the client form validation
	let vflag=true;
	if(name=="" || name.length==0){
		document.getElementById("snameErr").innerHTML="Student name is mandatory (CS)";
		vflag=false;
	}
	else if(name.length<3 || name.length>15){
		document.getElementById("snameErr").innerHTML="Student name must be minimum of 5 chars and maximum of 15 chars (CS)";
		vflag=false;
	}
	
	if(clgName=="" || clgName.length==0){
			document.getElementById("sclgNameErr").innerHTML="Student College Name is required (CS)";
			vflag=false;
		}
		else if(clgName.length<5 || clgName.length>15){
			document.getElementById("sclgNameErr").innerHTML="Student College Name must be between 5 and 15 characters (CS)";
			vflag=false;
		}
		
		
	if(dname=="" || dname.length==0){
		document.getElementById("dnameErr").innerHTML="Student Department Name is required. (CS)";
		vflag=false;
	}
	else if(dname.length<2 || dname.length>15){
		document.getElementById("dnameErr").innerHTML="Student Department Name must be between 2 and 15 characters. (CS)";
		vflag=false;
		}
				
				
	if(addrs=="" || addrs.length==0){
	document.getElementById("saddrsErr").innerHTML="Student Address is required. (CS)";
	vflag=false;
	}
	else if(addrs.length<4 || addrs.length>15){
		document.getElementById("saddrsErr").innerHTML="Student Address must be between 8 and 15 characters. (CS)";
		vflag=false;
	}
		
   if(avg=="" || avg.length==0){
   		document.getElementById("avgErr").innerHTML="Student Average is required. (CS)";
   		vflag=false;
   	}
	
   else if(isNaN(avg)){//if avg is Not a Number
	document.getElementById("avgErr").innerHTML="Student Average must be Numeric Value (CS)";
				vflag=false;
   }
   else if(avg<0 || avg>100){
	document.getElementById("avgErr").innerHTML="Student Average must be between 0 and 100. (CS)";
				vflag=false;
   }
	//change hidden box(vflag) value to true indicating that the client side form validations are done.
	if (vflag) {
	    frm.vflag1.value = "yes";
	  } else {
	    frm.vflag1.value = "no";
	  }
   
 return vflag;
 
 //if any of this conditions get satisfied you will  get  false,means there are validation errors
 
 //if none  of this conditions get satisfied you will get true,means there are no validation errors.
 
 //by default client side form validations will be applied because it will be loaded withthe form itself.
 //if you wrote only client side form validation,that is the best challenge because we can disable the client validations through settings.
 //then no validations will be displayed that is the biggest drawback.then we have to use server side client validation at  the back when client side is no working.
 
 //client side form validation data is validated the data then,it  will passed to the server side ,there it  will validate the data which alread been validated.then it is bad.

 //when ever client side form is lauched we should sent one signal to server side,wheather client side javascript is executed or not.if executed disable serverside form validation.
 //if not executed enable server side form validation 
}