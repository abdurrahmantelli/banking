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
import tr.com.sisbank.model.Branch;

/**
 * JavaBean Form controller that is used to search for <code>Branch</code>s by name.
 *
 */
@Controller
@RequestMapping("/findBranchsForm.do")
public class FindBranchsForm {

	private final IDatabaseService dbService;
	

	@Autowired
	public FindBranchsForm(IDatabaseService dbService) {
		this.dbService= dbService;
	}

    @InitBinder
    public void setAllowedFields(WebDataBinder dataBinder) {
        dataBinder.setDisallowedFields(new String[] {"id"});
    }

	@RequestMapping(method = RequestMethod.GET)
	public  String setupForm(Model model) {
		model.addAttribute("branch", new Branch());
		return "findBranchsForm";
	}

	@RequestMapping(method = RequestMethod.POST)
	public  String processSubmit(Branch branch, BindingResult result, Model model) {
		// find branches by name
		Collection<Branch> results = this.dbService.findBranchsForm(branch.getBranchName());
		if (results.size() < 1) {
			// no branches found
			result.rejectValue("branchName", "notFound", "not found");
			return "findBranchsForm";
		}
		if (results.size() > 1) {
			// multiple branches found
			model.addAttribute("selections", results);
			return "branchs";
		}
		else {
			// 1 branch found
			branch = results.iterator().next();
			return "redirect:branch.do?branchId=" + branch.getId();
		}
	}

}
