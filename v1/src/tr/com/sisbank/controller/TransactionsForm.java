package tr.com.sisbank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.BankAccount;



@Controller
@RequestMapping("/account.do")
@SessionAttributes("account")
public class TransactionsForm {

	private final IDatabaseService dbService;
	
	@Autowired
	public TransactionsForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

	@RequestMapping(method = RequestMethod.GET)
	public String setupForm(@RequestParam("accountId") int accountId, Model model) {
		BankAccount account = this.dbService.loadAccount(accountId);
		model.addAttribute("account", account);
		return "account";
	}

}
