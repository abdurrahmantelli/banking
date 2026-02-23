<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Find Branch:</h2>

<form:form modelAttribute="branch">
  <table>
    <tr>
      <th>
        Branch Name: <form:errors path="*" cssClass="errors"/>
        <br/> 
        <form:input path="branchName" size="30" maxlength="80"/>
      </th>
    </tr>
    <tr>
      <td><p class="submit"><input type="submit" value="Find Branchs"/></p></td>
    </tr>
  </table>
</form:form>

<br/>
<a href="<c:url value="/addBranchForm.do"/>">Add Branch</a>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
