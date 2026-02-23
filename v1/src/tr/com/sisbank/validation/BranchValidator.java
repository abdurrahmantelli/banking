package tr.com.sisbank.validation;


import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;

import tr.com.sisbank.model.Branch;

/**
 * <code>Validator</code> for <code>Branch</code> forms.
 *
 */
public class BranchValidator {

	public void validate(Branch branch, Errors errors) {
		if (!StringUtils.hasLength(branch.getBranchName())) {
			errors.rejectValue("branchName", "required", "required");
		}
		if (!StringUtils.hasLength(branch.getBranchCity())) {
			errors.rejectValue("branchCity", "required", "required");
		}
		if (!StringUtils.hasLength(branch.getBranchCounty())) {
			errors.rejectValue("branchCounty", "required", "required");
		}
		if (!StringUtils.hasLength(branch.getAddress())) {
			errors.rejectValue("address", "required", "required");
		}
		//if (!StringUtils.hasLength(branch.getZipcode())) {
		//	errors.rejectValue("zipcode", "required", "required");
		//}

	}

}
