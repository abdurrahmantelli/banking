package tr.com.sisbank.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;


public class Customer extends User{

	private int customerNo;
	private String customerName;
	private String customerSurname;
	private String email;
	private String phoneNumber;
	private String customerCity;
	private String customerCounty;
	private int zipCode;
	private String address;
	
	private Set<BankAccount> accounts;
	
	
	public int getCustomerNo() {
		return customerNo;
	}
	public void setCustomerNo(int customerNo) {
		this.customerNo = customerNo;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String name) {
		this.customerName = name;
	}
	public String getCustomerSurname() {
		return customerSurname;
	}
	public void setCustomerSurname(String surname) {
		this.customerSurname = surname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getCustomerCity() {
		return customerCity;
	}
	public void setCustomerCity(String city) {
		this.customerCity = city;
	}
	public String getCustomerCounty() {
		return customerCounty;
	}
	public void setCustomerCounty(String county) {
		this.customerCounty = county;
	}
	public int getZipCode() {
		return zipCode;
	}
	public void setZipCode(int zipCode) {
		this.zipCode = zipCode;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public List<BankAccount> getAccounts() {
		List<BankAccount> sortedAccounts = new ArrayList<BankAccount>(getAccountsInternal());
		PropertyComparator.sort(sortedAccounts, new MutableSortDefinition("accountName", true, true));
		return Collections.unmodifiableList(sortedAccounts);
	}
	
	
	protected void setAccountsInternal(Set<BankAccount> accounts) {
		this.accounts = accounts;
	}

	protected Set<BankAccount> getAccountsInternal() {
		if (this.accounts == null) {
			this.accounts = new HashSet<BankAccount>();
		}
		return this.accounts;
	}


	public void addAccount(BankAccount account) {
		getAccountsInternal().add(account);
		account.setCustomer(this);
	}
	
	public void removeAccount(BankAccount account) {
		getAccountsInternal().remove(account);
	}
	
	public BankAccount getAccount(String name) {
		return getAccount(name, false);
	}

	public BankAccount getAccount(String name, boolean ignoreNew) {
		name = name.toLowerCase();
		for (BankAccount account : getAccountsInternal()) {
			if (!ignoreNew || !account.isNew()) {
				String compName = account.getAccountName();
				compName = compName.toLowerCase();
				if (compName.equals(name)) {
					return account;
				}
			}
		}
		return null;
	}
	
	
	
}
