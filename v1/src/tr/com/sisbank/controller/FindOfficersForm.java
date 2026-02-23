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
import tr.com.sisbank.model.Officer;

/**
 * JavaBean Form controller that is used to search for <code>Officer</code>s by name.
 *
 */

@Controller
@RequestMapping("/findOfficers.do")
public class FindOfficersForm {

	private final IDatabaseService dbService;

	@Autowired
	public FindOfficersForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

	@RequestMapping(method = RequestMethod.GET)
	public  String setupForm(Model model) {
		model.addAttribute("officer", new Officer());
		return "findOfficers";
	}

	@RequestMapping(method = RequestMethod.POST)
	public  String processSubmit(Officer officer, BindingResult result, Model model) {
		// find officers by name
		Collection<Officer> results = this.dbService.findOfficers(officer.getOfficerName());
		if (results.size() < 1) {
			// no officers found
			result.rejectValue("officerName", "notFound", "not found");
			return "findOfficers";
		}
		if (results.size() > 1) {
			// multiple officers found
			model.addAttribute("selections", results);
			return "listOfficers";
		}
		else {
			// 1 officer found
			officer = results.iterator().next();
			return "redirect:officer.do?officerId=" + officer.getId();
		}
	}

}
