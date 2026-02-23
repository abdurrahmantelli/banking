<%@ include file=
"/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Customers:</h2>

<table>
	<tr>
		<th>Name</th>
		<th>Customer Number</th>
		<th>E-mail</th>
		<th>Phone Number</th>
		<th>City</th>
		<th>County</th>
		<th>Zipcode</th>
		<th>Address</th>
	</tr>
	
	<c:forEach var="customer" items="${selections}">
    <tr>
      <td>
          <a href="customer.do?customerId=${customer.id}">${customer.customerName} ${customer.customerSurname}  </a>
      </td>
      <td>${customer.customerNo}</td>
      <td>${customer.email}</td>
      <td>${customer.phoneNumber}</td>
      <td>${customer.customerCity}</td>
      <td>${customer.customerCounty}</td>
      <td>${customer.zipCode}</td>
      <td>${customer.address}</td>
      <td>
      <form method="POST" action="<c:url value="/deleteCustomer.do"/>" name="formDeleteCustomer${customer.id}">
            <input type="hidden" name="customerId" value="${customer.id}"/>
            <p class="submit"><input type="submit" value="Delete"/></p>
      </form>
      </td>
    </tr>
  </c:forEach>
</table>

<%@ include file="/WEB-INF/jsp/footer.jsp" %>
