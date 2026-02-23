<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2><c:if test="${branch.isNew()}">New </c:if>Branch:</h2>

<form:form modelAttribute="branch">
  <table>
    <tr>
      <th>
        Branch Name: <form:errors path="branchName" cssClass="errors"/>
        <br/>
        <form:input path="branchName" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        Branch City: <form:errors path="branchCity" cssClass="errors"/>
        <br/>
        <form:input path="branchCity" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        Branch County: <form:errors path="branchCounty" cssClass="errors"/>
        <br/>
        <form:input path="branchCounty" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <th>
        Zipcode: <form:errors path="zipcode" cssClass="errors"/>
        <br/>
        <form:input path="zipcode" size="20" maxlength="20"/>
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
          <c:when test="${branch.isNew()}">
            <p class="submit"><input type="submit" value="Add Branch"/></p>
          </c:when>
          <c:otherwise>
            <p class="submit"><input type="submit" value="Update Branch"/></p>
          </c:otherwise>
        </c:choose>
      </td>
    </tr>
  </table>
</form:form>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
