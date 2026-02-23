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
import tr.com.sisbank.model.Branch;

@Controller
@RequestMapping("/deleteBranch.do")
public class DeleteBranchForm {

	private final IDatabaseService dbService;

	@Autowired
	public DeleteBranchForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@RequestParam("branchId") int branchId, SessionStatus status, Model model) {
		Branch branch = this.dbService.loadBranch(branchId);
		this.dbService.deleteBranch(branch);
		Collection<Branch> branches = this.dbService.listBranches();
		status.setComplete();
		model.addAttribute("selections", branches);
		return "listOfficers";
	}
}
