package tr.com.sisbank.validation;


import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;

import tr.com.sisbank.model.Customer;

/**
 * <code>Validator</code> for <code>Customer</code> forms.
 *
 */
public class CustomerValidator {

	public void validate(Customer customer, Errors errors) {
		if (!StringUtils.hasLength(customer.getCustomerName())) {
			errors.rejectValue("customerName", "required", "required");
		}
		if (!StringUtils.hasLength(customer.getCustomerSurname())) {
			errors.rejectValue("customerSurname", "required", "required");
		}
		if (!StringUtils.hasLength(customer.getEmail())) {
			errors.rejectValue("customerName", "required", "required");
		}
		if (!StringUtils.hasLength(customer.getCustomerCity())) {
			errors.rejectValue("customerCity", "required", "required");
		}
		if (!StringUtils.hasLength(customer.getCustomerCounty())) {
			errors.rejectValue("customerCounty", "required", "required");
		}
		if (!StringUtils.hasLength(customer.getAddress())) {
			errors.rejectValue("address", "required", "required");
		}
		//if (!StringUtils.hasLength(customer.getZipcode())) {
		//	errors.rejectValue("zipcode", "required", "required");
		//}
		if (!StringUtils.hasLength(customer.getPhoneNumber())) {
			errors.rejectValue("customerName", "required", "required");
		}
		else {
			for (int i = 0; i < customer.getPhoneNumber().length(); ++i) {
				if ((Character.isDigit(customer.getPhoneNumber().charAt(i))) == false) {
					errors.rejectValue("telephone", "nonNumeric", "non-numeric");
					break;
				}
			}	
		}
		

	}

}
