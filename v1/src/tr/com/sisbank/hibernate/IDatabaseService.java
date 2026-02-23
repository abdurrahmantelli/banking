package tr.com.sisbank.hibernate;

import java.util.Collection;
import java.util.List;

import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Branch;
import tr.com.sisbank.model.Customer;
import tr.com.sisbank.model.Officer;
import tr.com.sisbank.model.Setting;

public interface IDatabaseService {

	

	Collection<Branch> findBranchsForm(String branchName);

	void storeBranch(Branch branch);

	void storeCustomer(Customer customer);
	void storeAccount(BankAccount account);
	Branch loadBranch(int id);
	Customer loadCustomer(int id);

	Collection<Customer> findCustomersForm(String customerSurname);

	void deleteBranch(Branch branch);

	void deleteCustomer(Customer customer);

	

	
	void storeOfficer(Officer officer);

	void deleteOfficer(Officer officer);

	Officer loadOfficer(int officerId);

	Collection<Officer> findOfficers(String officerName);

	List<Setting> getSettings();

	void storeSetting(Setting setting);

	void deleteSettings();

	void saveOrUpdateSettings(List<Setting> list);

	BankAccount loadAccount(int accountId);

	void deleteAccount(BankAccount account);
	
	Collection<Officer> listOfficers();

	Collection<Customer> listCustomers();

	Collection<Branch> listBranches();

	int getMaxAccountNumber();

	int getMaxCustomerNumber();

	BankAccount loadAccountByAccountNo(int receiverAccountNo);

}
