<%@page isELIgnored="false" import="java.lang.*"%>
<%@taglib uri="http://www.springframework.org/tags/form"  prefix="frm"%>

<h1 style="color: blue;text-align: center">Student Registration Form</h1>

<script lang="JavaScript" src="js/validation.js">
</script>

<link rel="stylesheet" type="text/css" href="css/style.css"/>
<%-- <frm:form action="register" method="post" modelAttribute="stu"> --%>

<frm:form action="register" method="post" modelAttribute="stu" onsubmit="return validation(this)">
<%-- 
<p style="color: red;text-align: center">
<frm:errors path="*"/>all form validation errors will be displayed here
</p> --%>


    <table bgcolor="cyan" border="1" align="center">
          <tr>
              <td>Enter Student Name:</td>
              <td><frm:input path="sname"/><frm:errors path="sname"/><span id="snameErr"/></td><%-- cssStyle="color:red" this is internally using span tag to display the error messages that why we directly linking external css file  with span tag & linking here automatically--%>
          </tr>
          <tr>
              <td>Enter Student College Name:</td>
              <td><frm:input path="sclgName"/><frm:errors path="sclgName"/><span id="sclgNameErr"/></td>
          </tr>
          <tr>
              <td>Enter Student Address:</td>
              <td><frm:input path="saddrs"/><frm:errors path="saddrs"/><span id="saddrsErr"/></td>
          </tr>
          <tr>
              <td>Enter Student Average:</td>
              <td><frm:input path="avg"/><frm:errors path="avg"/><span id="avgErr"/></td>
          </tr>
          
          <tr>
              <td>Department Name:</td>
              <td><frm:select path="dname"><%--model class field we have to specify here --%>
                    <frm:options items="${dnameList}"/><%--here we are getting items of the select box by specifying the model attribute name --%>           
              </frm:select><frm:errors path="dname"/><span id="dnameErr"/>
              </td>
          </tr>
          
          <tr>
               <td><frm:hidden path="vflag1"/></td>
          </tr>
          <tr>
          <td colspan="2" align="center"><input type="submit" value="register"></td>
          </tr>
    </table>
    
    <h1 style="text-align: center;"><a href="./"><img alt="Home" src="images/home1.png" width="50" height="50"></a></h1>
</frm:form>