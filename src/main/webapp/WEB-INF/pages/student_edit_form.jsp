<%@page isELIgnored="false" import="java.lang.*"%>
<%@taglib uri="http://www.springframework.org/tags/form"  prefix="frm"%>

<h1 style="color: blue;text-align: center">Student Edit Form</h1>

<script lang="JavaScript" src="js/validation.js">
</script>
<link rel="stylesheet" type="text/css" href="css/style.css"/>

                                                           <!--we have to call this function when we submit the data then client side form validation will be applied. -->
<frm:form action="edit" method="post" modelAttribute="stu" onsubmit="return validation(this)">
<%-- <p style="color: red;text-align: center">
<frm:errors path="*"/>all form validation errors will be displayed here
</p> --%>

    <table bgcolor="yellow" border="1" align="center">
          <tr>
              <td>Student No:</td>
              <td><frm:input path="sno" readonly="true"/></td>
          </tr>
          <tr>
              <td>Enter Student Name:</td>
              <!--only specific form validation error will be displayed here beside the input textbox,if you give it with the path name-->
              <td><frm:input path="sname"/><frm:errors path="sname"/><span id="snameErr"/></td>
          </tr>
          <tr>
              <td>Enter Student College Name:</td>
              <td><frm:input path="sclgName"/><frm:errors path="sclgName"/><span id="sclgNameErr"/></td>
          </tr>
          <tr>
              <td>Department Name:</td>
              <td><frm:select path="dname">
                    <frm:options items="${dnameList}"/>              
              </frm:select><frm:errors path="dname"/><span id="dnameErr"/>
              </td>
          </tr>
          <tr>
              <td>Enter Student Address:</td>
              <td><frm:input path="saddrs"/><span id="saddrsErr"/></td>
          </tr>
          <tr>
              <td>Enter Student Average:</td>
              <td><frm:input path="avg"/><frm:errors path="avg"/><span id="avgErr"/></td>
          </tr>
          
          <tr>
               <td><frm:hidden path="vflag1"/><!--if js is  active control  will go to js function that is linked with both the form pages,if js is executed then change vflag value to yes,that indicate client side form validations are done.  -->
               </td>
          </tr>
          
          <tr>
          <td colspan="2" align="center"><input type="submit" value="EditEmployee"></td>
          </tr>
    </table>
</frm:form>