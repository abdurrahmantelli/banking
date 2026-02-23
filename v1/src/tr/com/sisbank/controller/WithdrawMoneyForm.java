package tr.com.sisbank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.BankAccount;

/**
 * JavaBean Form controller that is used to edit an existing <code>Account</code>.
 *
 */
@Controller
@RequestMapping("/withdrawMoney.do")
@SessionAttributes("account")
public class WithdrawMoneyForm {
	
	

	private final IDatabaseService dbService;

	@Autowired
	public WithdrawMoneyForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

	@RequestMapping(method = RequestMethod.GET)
	public String setupForm(@RequestParam("accountId") int accountId, Model model) {
		BankAccount account = this.dbService.loadAccount(accountId);
		model.addAttribute("account", account);
		
		return "withdrawMoney";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@RequestParam("accountId") int accountId,@RequestParam("amount")int amount,SessionStatus status) {
		BankAccount account = this.dbService.loadAccount(accountId);
		if (amount > account.getBalance())
			System.err.println("Insufficient Balance!");
		else{

			int balance = account.getBalance() - amount;
			account.setBalance(balance);
			this.dbService.storeAccount(account);
		}
		status.setComplete();
		return "redirect:withdrawMoney.do?accountId=" + accountId;
	}

}
