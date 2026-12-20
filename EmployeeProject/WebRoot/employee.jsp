<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<form:form commandName="employeeCommand" action="employeeController.spr">

Employee ID:<input type="number" name="employeeId" min="1" max="99999" required/><br/>
Team:<form:input path="team" /><br/>
FirstName:<form:input path="firstName"/><br/>
LastName:<form:input path="lastName"/><br/>
NtLogin:<form:input path="ntlogin"/><br/>
IsActive:<form:radiobuttons items="${commonList}" path="isActive" itemLabel="value" itemValue="key"/><br/>
IsManager:<form:radiobuttons items="${commonList}" path="isManager" itemLabel="value" itemValue="key"/><br/>
Manager:<form:input path="manager"/><br/>
<input type="submit" value="InsertEmployee"/>

</form:form>