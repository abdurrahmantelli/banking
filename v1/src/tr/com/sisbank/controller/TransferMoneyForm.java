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
@RequestMapping("/transferMoney.do")
@SessionAttributes("account")
public class TransferMoneyForm {
	

	private final IDatabaseService dbService;

	@Autowired
	public TransferMoneyForm(IDatabaseService dbService) {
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
		
		return "transferMoney";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@RequestParam("accountId") int accountId,@RequestParam("amount")int amount,
			@RequestParam("receiverAccountNo")int receiverAccountNo, SessionStatus status) {
		
		BankAccount sender = this.dbService.loadAccount(accountId);
		BankAccount receiver = this.dbService.loadAccountByAccountNo(receiverAccountNo);
		
		if( receiver == null)
			System.err.println("Receiver Account Does Not Exists.");		
		else if (amount > sender.getBalance())
			System.err.println("Insufficient Balance.");
		else{
			int balance = sender.getBalance() - amount;
			sender.setBalance(balance);
			this.dbService.storeAccount(sender);
			int receiverBalance = receiver.getBalance() + amount;
			receiver.setBalance(receiverBalance);
			this.dbService.storeAccount(receiver);
		}
		status.setComplete();
		return "redirect:transferMoney.do?accountId=" + accountId;
	}

}
