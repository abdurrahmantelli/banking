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
import tr.com.sisbank.model.Officer;

@Controller
@RequestMapping("/deleteOfficer.do")
public class DeleteOfficerForm {

	private final IDatabaseService dbService;

	@Autowired
	public DeleteOfficerForm(IDatabaseService dbService) {
		this.dbService = dbService;
	}

	@RequestMapping(method = RequestMethod.POST)
	public String processSubmit(@RequestParam("officerId") int officerId, SessionStatus status, Model model) {
		Officer officer = this.dbService.loadOfficer(officerId);
		this.dbService.deleteOfficer(officer);
		Collection<Officer> officers = this.dbService.listOfficers();
		status.setComplete();
		model.addAttribute("selections", officers);
		return "listOfficers";
	}

}
