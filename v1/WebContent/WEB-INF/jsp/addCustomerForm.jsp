<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2><c:if test="${customer.isNew()}">New </c:if>Customer:</h2>

<form:form modelAttribute="customer">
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
         Name: <form:errors path="customerName" cssClass="errors"/>
        <br/>
        <form:input path="customerName" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        LastName: <form:errors path="customerSurname" cssClass="errors"/>
        <br/>
        <form:input path="customerSurname" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        E-mail: <form:errors path="email" cssClass="errors"/>
        <br/>
        <form:input path="email" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
       Phone Number: <form:errors path="phoneNumber" cssClass="errors"/>
        <br/>
        <form:input path="phoneNumber" size="30" maxlength="80"/>
      </th>
    </tr>
     <tr>
      <th>
        City: <form:errors path="customerCity" cssClass="errors"/>
        <br/>
        <form:input path="customerCity" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        County: <form:errors path="customerCounty" cssClass="errors"/>
        <br/>
        <form:input path="customerCounty" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        Zipcode: <form:errors path="zipCode" cssClass="errors"/>
        <br/>
        <form:input path="zipCode" size="20" maxlength="20"/>
      </th>
    </tr>
    <tr>
      <th>
        Address: <form:errors path="address" cssClass="errors"/>
        <br/>
        <form:input path="address" size="30" maxlength="80"/>
      </th>
    </tr>
    
    <tr>
      <td>
        <c:choose>
          <c:when test="${customer.isNew()}">
            <p class="submit"><input type="submit" value="Add Customer"/></p>
          </c:when>
          <c:otherwise>
            <p class="submit"><input type="submit" value="Update Customer"/></p>
          </c:otherwise>
        </c:choose>
      </td>
    </tr>
  </table>
</form:form>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
