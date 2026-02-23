<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Branchs:</h2>

<table>
  <tr>
  <thead>
    <th>Name</th>
    <th>City</th>
    <th>County</th>
    <th>Zipcode</th>
    <th>Address</th>
  </thead>
  </tr>
  <c:forEach var="branch" items="${selections}">
    <tr>
      <td>
          <a href="branch.do?branchId=${branch.id}">${branch.branchName} </a>
      </td>
      <td>${branch.branchCity}</td>
      <td>${branch.branchCounty}</td>
      <td>${branch.zipcode}</td>
      <td>${branch.address}</td>
      <td>
      <form method="POST" action="<c:url value="/deleteBranch.do"/>" name="formDeleteBranch${branch.id}">
            <input type="hidden" name="branchId" value="${branch.id}"/>
            <p class="submit"><input type="submit" value="Delete"/></p>
      </form>
      </td>
    </tr>
  </c:forEach>
</table>




<%@ include file="/WEB-INF/jsp/footer.jsp" %>
