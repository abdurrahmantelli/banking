<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Transactions</h2>

  <table>
    <tr>
	  <thead>
	    <th>Sender Account Number</th>
	    <th>Receiver Account Number</th>
	    <th>Transaction Date</th>
	    <th>Amount</th>
	  </thead>
 	</tr>

	<c:forEach var="officer" items="${selections}">
		<tr>
			<td>${transaction.senderAccountNo}</td>
			<td>${transaction.receiverAccountNo}</td>
			<td>${transaction.transactionDate}</td>
			<td>${transaction.amount}</td>
		</tr>
	</c:forEach>

</table>

  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
