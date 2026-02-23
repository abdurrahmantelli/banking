<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Officer Information</h2>

<form:form modelAttribute="item">
	<table>
		<tr>
			<th>EFT</th>
			<td><form:input path="eft" size="30" maxlength="30"/></td>
		</tr>
		<tr>
			<th>TRANSFER</th>
			<td><form:input path="transfer" size="30" maxlength="30"/></td>
		</tr>
		<tr>
			<td>
				<p class="submit">
					<input type="submit" value="Update Settings" />
				</p>
			</td>
		</tr>
	</table>
</form:form>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
