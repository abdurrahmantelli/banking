package tr.com.sisbank.validation;

import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;

import tr.com.sisbank.model.BankAccount;

/**
 * <code>Validator</code> for <code>Account</code> forms.
 *
 */
public class AccountValidator {

	public void validate(BankAccount account, Errors errors) {
		String name = account.getAccountName();
		if (!StringUtils.hasLength(name)) {
			errors.rejectValue("name", "required", "required");
		}
		if (!StringUtils.hasLength(name)) {
			errors.rejectValue("name", "required", "required");
		}
		else if (account.isNew() && account.getCustomer().getAccount(name, true) != null) {
			errors.rejectValue("name", "duplicate", "already exists");
		}
	}

}
