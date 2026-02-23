<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2><c:if test="${account.isNew()}">New </c:if>Account</h2>

<b>Customer:</b> ${account.customer.customerName} ${account.customer.customerSurname}
<br/>

<form:form modelAttribute="account">
  <table>
    <tr>
      <th>
        Name: <form:errors path="accountName" cssClass="errors"/>
        <br/>
        <form:input path="accountName" size="30" maxlength="30"/>
      </th>
    </tr>
    
    <tr>
      <th>
        Balance: <form:errors path="balance" cssClass="errors"/>
        <br/>
        <form:input path="balance" size="10" maxlength="10"/> 
      </th>
    </tr>
    <tr>
      <td>
        <c:choose>
          <c:when test="${account.isNew()}">
            <p class="submit"><input type="submit" value="Add Account"/></p>
          </c:when>
          <c:otherwise>
            <p class="submit"><input type="submit" value="Update Account"/></p>
          </c:otherwise>
        </c:choose>
      </td>
    </tr>
  </table>
</form:form>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
