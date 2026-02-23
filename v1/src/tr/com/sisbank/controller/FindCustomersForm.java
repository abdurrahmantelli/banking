package tr.com.sisbank.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.Customer;

/**
 * JavaBean Form controller that is used to search for <code>Customer</code>s by
 * last name.
 *
 */
@Controller
@RequestMapping("/findCustomersForm.do")
public class FindCustomersForm {

	private final IDatabaseService dbService;
	

	@Autowired
	public FindCustomersForm(IDatabaseService dbService) {
		this.dbService= dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

	@RequestMapping(method = RequestMethod.GET)
	public  String setupForm(Model model) {
		model.addAttribute("customer", new Customer());
		return "findCustomersForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public  String processSubmit(Customer customer, BindingResult result, Model model) {
		// find customers by last name
		Collection<Customer> results = this.dbService.findCustomersForm(customer.getCustomerSurname());
		if (results.size() < 1) {
			// no customer found
			result.rejectValue("customerSurname", "notFound", "not found");
			return "findCustomersForm";
		}
		if (results.size() > 1) {
			// multiple customers found
			model.addAttribute("selections", results);
			return "customers";
		}
		else {
			// 1 customer found
			customer = results.iterator().next();
			return "redirect:customer.do?customerId=" + customer.getId();
		}
	}

}
