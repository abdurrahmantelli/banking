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
import tr.com.sisbank.validation.AccountValidator;

/**
 * JavaBean Form controller that is used to edit an existing <code>Account</code>.
 *
 */
@Controller
@RequestMapping("/editAccount.do")
@SessionAttributes("account")
public class EditAccountForm {

	private final IDatabaseService dbService;

	@Autowired
	public EditAccountForm(IDatabaseService dbService) {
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
		return "addAccountForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute("account") BankAccount account, BindingResult result, SessionStatus status) {
		new AccountValidator().validate(account, result);
		if (result.hasErrors()) {
			return "addAccountForm";
		}
		else {
			this.dbService.storeAccount(account);
			status.setComplete();
			return "redirect:customer.do?customerId=" + account.getCustomer().getId();
		}
	}

}
