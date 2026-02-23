<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Officer Information</h2>

  <table>
    <tr>
	  <thead>
	    <th>Name</th>
	    <th>Email</th>
	  </thead>
 	</tr>

	<c:forEach var="officer" items="${selections}">
		<tr>
			<td><a href="officer.do?officerId=${officer.id}">${officer.officerName}</a>
			</td>
			<td>${officer.email}</td>
			<td>
				<form method="POST" action="<c:url value="/deleteOfficer.do"/>" name="formDeleteOfficer${officer.id}">
					<input type="hidden" name="officerId" value="${officer.id}" />
					<p class="submit">
						<input type="submit" value="Delete" />
					</p>
				</form>
			</td>
		</tr>
	</c:forEach>

</table>

  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
