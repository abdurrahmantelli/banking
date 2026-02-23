<%@ include file="/WEB-INF/jsp/includes.jsp" %>
<%@ include file="/WEB-INF/jsp/header.jsp" %>

<h2>Account Information</h2>

  <table>
    <tr>
      <th>Name</th>
      <td><b>${account.accountName}</b></td>
    </tr>
     <tr>
      <th>Account Number</th>
      <td><b>${account.accountNumber}</b></td>
    </tr>
    <tr>
      <th>Account Balance</th>
      <td><b>${account.balance}</b></td>
    </tr>
  </table>
  
  
  <table class="table-buttons">
    <tr>
    
      <td colspan="3" align="center">
        <form method="POST" action="<c:url value="/depositMoney.do"/>" name="formDeposit${account.id}">
        <b>Amount to Deposit: </b>  <input type="text" name="amount" />
        <p><input type="checkbox" name="box" /> <b>Transaction Price </b></p>
            <input type="hidden" name="accountId" value="${account.id}"/>
            <p class="submit"><input type="submit" value="Deposit Money"/></p>
        </form>
      </td>
    </table>
  

  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
