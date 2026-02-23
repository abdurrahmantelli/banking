
package tr.com.sisbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import tr.com.sisbank.hibernate.IDatabaseService;
import tr.com.sisbank.model.Setting;
import tr.com.sisbank.model.SettingItem;

@Controller
public class SisbankController {

	private final IDatabaseService dbService;
	private List<Setting> list;

	@Autowired
	public SisbankController(IDatabaseService dbService) {
		this.dbService = dbService;
	}

	@RequestMapping("/branch.do")
	public ModelMap branchHandler(@RequestParam("branchId") int branchId) {
		return new ModelMap(this.dbService.loadBranch(branchId));
	}
	@RequestMapping("/customer.do")
	public ModelMap customerHandler(@RequestParam("customerId") int customerId) {
		return new ModelMap(this.dbService.loadCustomer(customerId));
	}

	@RequestMapping(value="/listSettings", method = RequestMethod.GET)
	public ModelMap settingsHandler() {
		
		list = this.dbService.getSettings();
		SettingItem item = new SettingItem();
		for (Setting setting : list) {
			if(setting.getKey().compareTo("EFT") == 0){
				item.setEft(setting.getValue());
			}else if(setting.getKey().compareTo("TRANSFER") == 0){
				item.setTransfer(setting.getValue());
			}
		}
		
		return new ModelMap("item",item);
	}
	
	@RequestMapping(value="/listSettings", method = RequestMethod.POST)
	public String saveSettingsHandler(@ModelAttribute SettingItem item, BindingResult result, SessionStatus status) {
		for (Setting setting : list) {
			if(setting.getKey().compareTo("EFT") == 0){
				setting.setValue(item.getEft());
			}else if(setting.getKey().compareTo("TRANSFER") == 0){
				setting.setValue(item.getTransfer());
			}
			this.dbService.storeSetting(setting);
		}
		
		status.setComplete();
		return "redirect:welcome.do";
	}
	

	@RequestMapping("/officer.do")
	public ModelMap officerHandler(@RequestParam("officerId") int officerId) {
		return new ModelMap(this.dbService.loadOfficer(officerId));
	}
	

}
