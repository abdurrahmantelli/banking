<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Officer Information</h2>

  <table>
    <tr>
      <th>Name</th>
      <td><b>${officer.officerName}</b></td>
    </tr>
     <tr>
      <th>Email</th>
      <td><b>${officer.email}</b></td>
    </tr>
  </table>

  <table class="table-buttons">
    <tr>
      <td colspan="2" align="center">
        <form method="GET" action="<c:url value="/editOfficer.do"/>">
          <input type="hidden" name="officerId" value="${officer.id}"/>
          <p class="submit"><input type="submit" value="Edit Officer"/></p>
        </form>
      </td>
      <td colspan="2" align="center">
        <form method="POST" action="<c:url value="/deleteOfficer.do"/>" name="formDeleteOfficer${officer.id}">
            <input type="hidden" name="officerId" value="${officer.id}"/>
            <p class="submit"><input type="submit" value="Delete Officer"/></p>
        </form>
      </td>
    </tr>
      <td colspan="3" align="center">
        <form method="GET" action="<c:url value="/addOfficerForm.do"/>">
          <input type="hidden" name="officerId" value="${officer.id}"/>
          <p class="submit"><input type="submit" value="Add New Officer"/></p>
        </form>
      </td>
    </tr>
  </table>
  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
