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
import tr.com.sisbank.model.Customer;
import tr.com.sisbank.validation.CustomerValidator;

/**
 * JavaBean Form controller that is used to edit an existing <code>Customer</code>.
 *
 */
@Controller
@RequestMapping("/editCustomer.do")
@SessionAttributes(types = Customer.class)
public class EditCustomerForm {

	private final IDatabaseService dbService;

	@Autowired
	public EditCustomerForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

	@RequestMapping(method = RequestMethod.GET)
	public String setupForm(@RequestParam("customerId") int customerId, Model model) {
		Customer customer= this.dbService.loadCustomer(customerId);
		model.addAttribute(customer);
		return "addCustomerForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute Customer customer, BindingResult result, SessionStatus status) {
		new CustomerValidator().validate(customer, result);
	if (result.hasErrors()) {
		return "addCustomerForm";
	}
		else {
			this.dbService.storeCustomer(customer);
			status.setComplete();
			return "redirect:customer.do?customerId="+customer.getId() ;
		}
	}

}
