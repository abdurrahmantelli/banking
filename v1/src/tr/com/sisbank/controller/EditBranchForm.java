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
import tr.com.sisbank.model.Branch;
import tr.com.sisbank.validation.BranchValidator;

/**
 * JavaBean Form controller that is used to edit an existing <code>Branch</code>.
 *
 */
@Controller
@RequestMapping("/editBranch.do")
@SessionAttributes(types = Branch.class)
public class EditBranchForm {

	private final IDatabaseService dbService;

	@Autowired
	public EditBranchForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

	@RequestMapping(method = RequestMethod.GET)
	public String setupForm(@RequestParam("branchId") int branchId, Model model) {
		Branch branch= this.dbService.loadBranch(branchId);
		model.addAttribute(branch);
		return "addBranchForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@ModelAttribute Branch branch, BindingResult result, SessionStatus status) {
		new BranchValidator().validate(branch, result);
	if (result.hasErrors()) {
		return "addBranchForm";
	}
		else {
			this.dbService.storeBranch(branch);
			status.setComplete();
			return "redirect:branch.do?branchId="+branch.getId() ;
		}
	}

}
