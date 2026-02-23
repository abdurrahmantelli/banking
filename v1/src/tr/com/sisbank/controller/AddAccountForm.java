package tr.com.sisbank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Customer;
import tr.com.sisbank.validation.AccountValidator;

/**
 * JavaBean form controller that is used to add a new <code>Account</code> to the
 * system.
 *
 */
@Controller
@RequestMapping("/addAccountForm.do")
@SessionAttributes("account")
public class AddAccountForm {

	private final IDatabaseService dbService;
	Customer customer;
	
	@Autowired
	public AddAccountForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

    @RequestMapping(method = RequestMethod.GET)
	public String setupForm(@RequestParam("customerId") int customerId, Model model) {
		this.customer = this.dbService.loadCustomer(customerId);
		BankAccount account = new BankAccount ();
		this.customer.addAccount(account);
		model.addAttribute("account", account);
		return "addAccountForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute("account") BankAccount account, BindingResult result, SessionStatus status) {
		new AccountValidator().validate(account, result);
		if (result.hasErrors()) {
			return "addAccountForm";
		}
		else {
			int max = this.dbService.getMaxAccountNumber();
			account.setAccountNumber(max+1);
			this.dbService.storeAccount(account);
			status.setComplete();
			return "redirect:customer.do?customerId=" + customer.getId();
		}
	}

}
