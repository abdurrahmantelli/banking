<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Find Officers:</h2>

<form:form modelAttribute="officer">
  <table>
    <tr>
      <th>
        Name: <form:errors path="*" cssClass="errors"/>
        <br/> 
        <form:input path="officerName" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <td><p class="submit"><input type="submit" value="Find Officers"/></p></td>
    </tr>
  </table>
</form:form>

<br/>
<a href="<c:url value="/addOfficerForm.do"/>">Add Officer</a>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
