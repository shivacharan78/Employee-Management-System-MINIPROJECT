<%@page isELIgnored="false" import="java.util.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<h1 style="color: red;text-align: center"><u>STUDENTS REPORT</u></h1>
<c:choose>
<c:when test="${!empty studInfo}">
     <table bgcolor="cyan" align="center" border="1">
      <tr bgcolor="yellow"><th>Student_RollNo</th> <th>Student_Name</th> <th>Student_CollegeName</th> <th>Department_Name</th> <th>Student_Addrs</th> <th>Student_Avg</th> <th>Student_Result</th> <th>Operations</th></tr>
      <c:forEach var="std" items="${studInfo}">
          <tr bgcolor="pink"> 
             <td>${std.sno}</td>
             <td>${std.sname}</td>
             <td>${std.sclgName}</td>
             <td>${std.dname}</td>
             <td>${std.saddrs}</td>
             <td>${std.avg}</td>
             <td bgcolor="purple" style="color: white">${std.result}</td>
             <td>
             <a href="edit?sno=${std.sno}"><img alt="edit" src="images/edit.jpeg" width="50" height="50"></a>
             <a href="delete?sno=${std.sno}"><img alt="delete" src="images/delete.png" width="50" height="50" onclick="return confirm('Are you sure to delete the Record?')"></a><%--if i don't write the return statement if press ok it will delete , if press cancel it will delete --%>
             </td>
             
          </tr>
      </c:forEach>
      </table>   
</c:when>
<c:otherwise>
  <h1 style="color: red;text-align: center">Records not Found</h1>
</c:otherwise>
</c:choose>
<h2 style="color: green;text-align: center">${resultMsg}</h2>
<h1 style="text-align: center"><a href="register"><img alt="add" src="images/add1.png" width="50" height="50"> </a> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<a href="./"><img alt="home" src="images/home1.png" width="50" height="50"></a></h1>