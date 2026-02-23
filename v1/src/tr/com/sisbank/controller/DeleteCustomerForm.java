package tr.com.sisbank.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.Customer;

@Controller
@RequestMapping("/deleteCustomer.do")
public class DeleteCustomerForm {

	private final IDatabaseService dbService;

	@Autowired
	public DeleteCustomerForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@RequestParam("customerId") int customerId, SessionStatus status, Model model) {
		Customer customer = this.dbService.loadCustomer(customerId);
		this.dbService.deleteCustomer(customer);
		Collection<Customer> customers = this.dbService.listCustomers();
		status.setComplete();
		model.addAttribute("selections", customers);
		return "customers";
	}
}
