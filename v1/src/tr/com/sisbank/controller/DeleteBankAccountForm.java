package tr.com.sisbank.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Customer;

@Controller
@RequestMapping("/deleteBankAccount.do")
public class DeleteBankAccountForm {

	private final IDatabaseService dbService;
	private Customer customer;

	@Autowired
	public DeleteBankAccountForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@RequestParam("accountId") int accountId, SessionStatus status) {
		BankAccount account = this.dbService.loadAccount(accountId);
		customer = account.getCustomer();
		customer.removeAccount(account);
		this.dbService.deleteAccount(account);
		status.setComplete();
		return "redirect:customer.do?customerId=" + customer.getId();
	}

}
