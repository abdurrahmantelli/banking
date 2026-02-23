<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Find Customer:</h2>

<form:form modelAttribute="customer">
  <table>
    <tr>
      <th>
        Customer Name: <form:errors path="*" cssClass="errors"/>
        <br/> 
        <form:input path="customerSurname" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <td><p class="submit"><input type="submit" value="Find Customers"/></p></td>
    </tr>
  </table>
</form:form>

<br/>
<a href="<c:url value="/addCustomerForm.do"/>">Add Customer</a>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
