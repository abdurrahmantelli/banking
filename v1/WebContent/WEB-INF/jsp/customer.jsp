<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Customer Information</h2>

  <table>
    <tr>
      <th>Name</th>
      <td><b>${customer.customerName}</b></td>
    </tr>
    <tr>
      <th>Last Name</th>
      <td><b>${customer.customerSurname}</b></td>
    </tr>
    
  	<tr>
      <th>Customer Number</th>
      <td><b>${customer.customerNo}</b></td>
    </tr>
  <tr>
      <th>E-mail</th>
      <td><b>${customer.email}</b></td>
    </tr>
    <tr>
      <th>Phone Number</th>
      <td><b>${customer.phoneNumber}</b></td>
    </tr>
    <tr>
      <th>City</th>
      <td>${customer.customerCity}</td>
    </tr>
    <tr>
      <th>County</th>
      <td>${customer.customerCounty}</td>
    </tr>
    <tr>
      <th>Zipcode</th>
      <td>${customer.zipCode}</td>
    </tr>
    <tr>
      <th>Address</th>
      <td>${customer.address}</td>
    </tr>
    
  </table>
  <table class="table-buttons">
    <tr>
      <td colspan="2" align="center">
        <form method="GET" action="<c:url value="/editCustomer.do"/>">
          <input type="hidden" name="customerId" value="${customer.id}"/>
          <p class="submit"><input type="submit" value="Edit Customer"/></p>
        </form>
      </td>
     <td >
      <form method="POST" action="<c:url value="/deleteCustomer.do"/>" name="formDeleteCustomer${customer.id}">
            <input type="hidden" name="customerId" value="${customer.id}"/>
            <p class="submit"><input type="submit" value="Delete Customer"/></p>
      </form>
      </td>
       <td>
        <form method="GET" action="<c:url value="/addAccountForm.do"/>" name="formAddAcoount">
          <input type="hidden" name="customerId" value="${customer.id}"/>
          <p class="submit"><input type="submit" value="Add Account"/></p>
        </form>
      </td>
     
      </tr>
  </table>


 <h2>Accounts</h2>

  <c:forEach var="account" items="${customer.accounts}">
    <table width="94%">
      <tr>
        <td valign="top">
          <table>
            <tr>
              <th>Account Name</th>
              <td>
          		<b>${account.accountName}</b>
      		  </td>
            </tr>
            <tr>
              <th>Account Number</th>
              <td>${account.accountNumber}</td>
            </tr>
            <tr>
              <th>Balance</th>
              <td>${account.balance}</td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    
    <table class="table-buttons">
      <tr>
        <td>
          <form method="GET" action="<c:url value="/withdrawMoney.do"/>" name="formWithdraw${account.id}">
            <input type="hidden" name="accountId" value="${account.id}"/>
            <p class="submit"><input type="submit" value="Withdraw Money"/></p>
          </form>
        </td>
        <td>
          <form method="GET" action="<c:url value="/depositMoney.do"/>" name="formDeposit${account.id}">
            <input type="hidden" name="accountId" value="${account.id}"/>
            <p class="submit"><input type="submit" value="Deposit Money"/></p>
          </form>
        </td>
        <td>
          <form method="GET" action="<c:url value="/transferMoney.do"/>" name="formTransfer${account.id}">
            <input type="hidden" name="accountId" value="${account.id}"/>
            <p class="submit"><input type="submit" value="Transfer Money"/></p>
          </form>
        </td>
      	<td colspan="2" align="center">
        	<form method="POST" action="<c:url value="/deleteBankAccount.do"/>" name="formDeleteAccounts${account.id}">
            	<input type="hidden" name="accountId" value="${account.id}"/>
           	 <p class="submit"><input type="submit" value="Delete Account"/></p>
        </form>
      </td>
      </tr>
    </table>
  </c:forEach>

  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
