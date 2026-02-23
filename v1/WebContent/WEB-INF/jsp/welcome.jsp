<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<img src="images/bank.jpg" align="right" style="position:relative;right:30px;">
<h2><fmt:message key="welcome"/> ${username}</h2>

<ul>
	<c:forEach var="menuUrl" items="${menuUrlList}">
		<li><a href="<c:url value="/${menuUrl.url}"/>">${menuUrl.label}</a></li>
	</c:forEach>
</ul>

<p>&nbsp;</p>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
