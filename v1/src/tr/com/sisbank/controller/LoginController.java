package tr.com.sisbank.controller;
 
import java.security.Principal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import tr.com.sisbank.web.MenuUrl;
 
@Controller
public class LoginController {
 
	private final static List<MenuUrl> adminUrlList = new ArrayList<MenuUrl>();
	private final static List<MenuUrl> officerUrlList = new ArrayList<MenuUrl>();
	private final static List<MenuUrl> userUrlList = new ArrayList<MenuUrl>();
	
	static{
		adminUrlList.add(new MenuUrl("Add Officer","addOfficerForm.do"));
		adminUrlList.add(new MenuUrl("Find Officer","findOfficers.do"));
		adminUrlList.add(new MenuUrl("Add Branch","addBranchForm.do"));
		adminUrlList.add(new MenuUrl("Find Branch","findBranchsForm.do"));
		adminUrlList.add(new MenuUrl("Show Settings","listSettings.do"));
		
		officerUrlList.add(new MenuUrl("Add Customer","addCustomerForm.do"));
		officerUrlList.add(new MenuUrl("Find Customer","findCustomersForm.do"));
		
//		userUrlList.add(new MenuUrl("Find Owner","findOwners.do"));
//		userUrlList.add(new MenuUrl("Display all veterinarians","vets.do"));
	}
	
	
	@RequestMapping(value="/welcome", method = RequestMethod.GET)
	public String printWelcome(ModelMap model, Principal principal) {
 
		String name = principal.getName();
		Collection<GrantedAuthority> authorities = SecurityContextHolder.getContext().getAuthentication().getAuthorities();
		if(authorities.size() != 1){
			model.addAttribute("error", "true");
			return "login";
		}
		
		for (GrantedAuthority authority : authorities) {
			if(authority.getAuthority().compareTo("ROLE_ADMIN") == 0){
				model.addAttribute("menuUrlList", adminUrlList);
			}else if(authority.getAuthority().compareTo("ROLE_OFFICER") == 0){
				model.addAttribute("menuUrlList", officerUrlList);
			}else if(authority.getAuthority().compareTo("ROLE_USER") == 0){
				model.addAttribute("menuUrlList", userUrlList);
			}
			break;
		}
		model.addAttribute("username", name);
		return "welcome";
 
	}
 
	@RequestMapping(value="/login", method = RequestMethod.GET)
	public String login(ModelMap model) {
 
		return "login";
 
	}
	
	@RequestMapping(value="/loginfailed", method = RequestMethod.GET)
	public String loginerror(ModelMap model) {
 
		model.addAttribute("error", "true");
		return "login";
 
	}
	
	@RequestMapping(value="/logout", method = RequestMethod.GET)
	public String logout(ModelMap model) {
 
		return "login";
 
	}
	
}