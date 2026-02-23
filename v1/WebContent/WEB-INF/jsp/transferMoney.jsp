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
    
      <td colspan="2" align="center">
        <form method="POST" action="<c:url value="/transferMoney.do"/>">
        <br/><b>Receiver Account Number: </b>  <input type="text" name="receiverAccountNo" />
        <br/><b>Amount to Transfer:      </b>  <input type="text" name="amount" /> 
        <br/><input type="checkbox" name="box" /> <b>Transaction Price </b> 
          <input type="hidden" name="accountId" value="${account.id}"/>
          <p class="submit"><input type="submit" value="Transfer"/></p>
        </form>
      </td>
      
    </tr>
  </table>

  
<%@ include file="/WEB-INF/jsp/footer.jsp" %>
