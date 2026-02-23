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
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.Customer;

/**
 * JavaBean form controller that is used to add a new <code>Customer</code> to
 * the system.
 *
 */
@Controller
@RequestMapping("/addCustomerForm.do")
@SessionAttributes(types = Customer.class)
public class AddCustomerForm {

	private final IDatabaseService dbService;

	@Autowired
	public AddCustomerForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

    @RequestMapping(method = RequestMethod.GET)
	public String setupForm(Model model) {
		Customer customer = new Customer();
		model.addAttribute(customer);
		return "addCustomerForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute Customer customer, BindingResult result, SessionStatus status) {

		if(customer.getPassword().compareTo(customer.getReenteredPassword()) != 0){
			return "addCustomerForm";
		}
		customer.setAuthority("ROLE_USER");
		
		int max = this.dbService.getMaxCustomerNumber();
		customer.setCustomerNo(max+1);
		
		this.dbService.storeCustomer(customer);
		status.setComplete();
		return "redirect:customer.do?customerId=" + customer.getId();

	}

}
