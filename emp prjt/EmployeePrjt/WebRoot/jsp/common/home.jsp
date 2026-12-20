<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en"><head><title>Find an employee</title></head>
<body>
<h1>Find an employee</h1>
<form method="get" action="<c:url value='/BaseLayoutEmployeeController.spr'/>">
  <label>Employee ID <input name="employeeId" type="number" min="1" max="99999" required></label>
  <button>Search</button>
</form>
<p><c:out value="${message}"/></p>
<c:if test="${not empty employee}">
  <p><c:out value="${employee.firstName}"/> <c:out value="${employee.lastName}"/></p>
</c:if>
</body></html>
