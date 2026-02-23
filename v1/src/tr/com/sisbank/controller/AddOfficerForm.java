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
import tr.com.sisbank.model.Officer;
import tr.com.sisbank.validation.OfficerValidator;

/**
 * JavaBean form controller that is used to add a new <code>Officer</code> to
 * the system.
 *
 */

@Controller
@RequestMapping("/addOfficerForm.do")
@SessionAttributes(types = Officer.class)
public class AddOfficerForm {

	private final IDatabaseService dbService;

	@Autowired
	public AddOfficerForm(IDatabaseService dbserver) {
		this.dbService = dbserver;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

    @RequestMapping(method = RequestMethod.GET)
	public String setupForm(Model model) {
		Officer officer = new Officer();
		model.addAttribute(officer);
		return "addOfficerForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute Officer officer, BindingResult result, SessionStatus status) {
		new OfficerValidator().validate(officer, result);
		if (result.hasErrors()) {
			return "addOfficerForm";
		}
		else {
			if(officer.getPassword().compareTo(officer.getReenteredPassword()) != 0){
				return "addOfficerForm";
			}
			officer.setAuthority("ROLE_OFFICER");
			
			this.dbService.storeOfficer(officer);
			status.setComplete();
			return "redirect:officer.do?officerId=" + officer.getId();
		}
	}

}
