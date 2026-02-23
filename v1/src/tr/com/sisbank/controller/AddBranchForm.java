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
import tr.com.sisbank.model.Branch;

/**
 * JavaBean form controller that is used to add a new <code>Branch</code> to
 * the system.
 *
 */
@Controller
@RequestMapping("/addBranchForm.do")
@SessionAttributes(types = Branch.class)
public class AddBranchForm {

	private final IDatabaseService dbService;

	@Autowired
	public AddBranchForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

    @RequestMapping(method = RequestMethod.GET)
	public String setupForm(Model model) {
		Branch branch = new Branch();
		model.addAttribute(branch);
		return "addBranchForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute Branch branch, BindingResult result, SessionStatus status) {
//		new OwnerValidator().validate(owner, result);
//		if (result.hasErrors()) {
//			return "ownerForm";
//		}
//		else {
			this.dbService.storeBranch(branch);
			status.setComplete();
			return "redirect:branch.do?branchId=" + branch.getId();
//		}
	}

}
