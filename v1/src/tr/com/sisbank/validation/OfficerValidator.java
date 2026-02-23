package tr.com.sisbank.validation;

import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;

import tr.com.sisbank.model.Officer;

/**
 * <code>Validator</code> for <code>Owner</code> forms.
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 */
public class OfficerValidator {

	public void validate(Officer officer, Errors errors) {
		
		if (!StringUtils.hasLength(officer.getOfficerName())) {
			errors.rejectValue("officerName", "required", "required");
		}
		if (!StringUtils.hasLength(officer.getEmail())) {
			errors.rejectValue("email", "required", "required");
		}
	}

}
