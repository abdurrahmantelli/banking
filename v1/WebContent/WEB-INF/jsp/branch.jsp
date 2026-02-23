<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Branch Information</h2>

  <table>
    <tr>
      <th>Name</th>
      <td><b>${branch.branchName}</b></td>
    </tr>
    
    <tr>
      <th>City</th>
      <td>${branch.branchCity}</td>
    </tr>
    <tr>
      <th>County</th>
      <td>${branch.branchCounty}</td>
    </tr>
    <tr>
      <th>Zipcode</th>
      <td>${branch.zipcode}</td>
    </tr>
    <tr>
      <th>Address</th>
      <td>${branch.address}</td>
    </tr>
    
  </table>
  <table class="table-buttons">
    <tr>
      <td colspan="2" align="center">
        <form method="GET" action="<c:url value="/editBranch.do"/>">
          <input type="hidden" name="branchId" value="${branch.id}"/>
          <p class="submit"><input type="submit" value="Edit Branch"/></p>
        </form>
      </td>
     
      <td>
        <form method="GET" action="<c:url value="/addBranchForm.do"/>" name="formAddBranch">
          <input type="hidden" name="branchId" value="${branch.id}"/>
          <p class="submit"><input type="submit" value="Add New Branch"/></p>
        </form>
      </td>
      <td >
        <form method="POST" action="<c:url value="/deleteBranch.do"/>" name="formDeleteBranch${branch.id}">
            <input type="hidden" name="branchId" value="${branch.id}"/>
            <p class="submit"><input type="submit" value="Delete"/></p>
      </form>
      </td>
      
    </tr>
  </table>
    
  

  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
