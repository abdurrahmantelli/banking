<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2><c:if test="${officer.isNew()}">New </c:if>Officer:</h2>

<form:form modelAttribute="officer">
  <table>
  <tr>
      <th>
         Username: <form:errors path="username" cssClass="errors"/>
        <br/>
        <form:input path="username" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
         Password: <form:errors path="password" cssClass="errors"/>
        <br/>
        <form:input path="password" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
         Re-enter Password: <form:errors path="reenteredPassword" cssClass="errors"/>
        <br/>
        <form:input path="reenteredPassword" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
    	<td><br/></td>	
    </tr>
    <tr>
      <th>
        Name: <form:errors path="officerName" cssClass="errors"/>
     	<br/>
      	<form:input path="officerName" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        Email: <form:errors path="email" cssClass="errors"/>
     	 <br/>
      	<form:input path="email" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <td>
        <c:choose>
          <c:when test="${officer.isNew()}">
            <p class="submit"><input type="submit" value="Add Officer"/></p>
          </c:when>
          <c:otherwise>
            <p class="submit"><input type="submit" value="Update Officer"/></p>
          </c:otherwise>
        </c:choose>
      </td>
    </tr>
  </table>
</form:form>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
