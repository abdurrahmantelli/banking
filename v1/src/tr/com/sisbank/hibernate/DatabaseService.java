package tr.com.sisbank.hibernate;

import java.util.Collection;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Branch;
import tr.com.sisbank.model.Customer;
import tr.com.sisbank.model.Officer;
import tr.com.sisbank.model.Setting;

@Repository
@Transactional
public class DatabaseService implements IDatabaseService {

	@Autowired
	private SessionFactory sessionFactory;



	@Transactional(readOnly = true)
	public Branch loadBranch(int id) {
		return (Branch) sessionFactory.getCurrentSession().load(Branch.class,id);
	}

	@Transactional(readOnly = true)
	public Customer loadCustomer(int id) {
		return (Customer) sessionFactory.getCurrentSession().load(Customer.class,id);
	}

	public void storeBranch(Branch branch) {

		sessionFactory.getCurrentSession().merge(branch);
	}
	public void storeCustomer(Customer customer) {

		sessionFactory.getCurrentSession().merge(customer);
	}
	public void storeAccount(BankAccount account) {

		sessionFactory.getCurrentSession().merge(account);
	}
	@SuppressWarnings("unchecked")
	@Override
	public Collection<Branch> findBranchsForm(String branchName) {
		return sessionFactory.getCurrentSession().createQuery("from Branch branch where branch.branchName like :branchName")
				.setString("branchName", branchName + "%").list();
	}

	@SuppressWarnings("unchecked")
	@Override
	public Collection<Customer> findCustomersForm(String customerSurname) {
		return sessionFactory.getCurrentSession().createQuery("from Customer customer where customer.customerSurname like :customerSurname")
				.setString("customerSurname", customerSurname + "%").list();
	}



	@Override
	public void deleteBranch(Branch branch) {
		sessionFactory.getCurrentSession().delete(branch);
	}
	@Override
	public void deleteCustomer(Customer customer) {
		sessionFactory.getCurrentSession().delete(customer);
	}



	


	@Override
	public void storeOfficer(Officer officer) {
		sessionFactory.getCurrentSession().merge(officer);		
	}

	@Override
	public void deleteOfficer(Officer officer) {
		sessionFactory.getCurrentSession().delete(officer);
	}

	@Override
	public Officer loadOfficer(int officerId) {
		return (Officer) sessionFactory.getCurrentSession().load(Officer.class, officerId);
	}

	@Override
	@Transactional(readOnly = true)
	@SuppressWarnings("unchecked")
	public Collection<Officer> findOfficers(String officerName) {
		return sessionFactory.getCurrentSession().createQuery("from Officer officer where officer.officerName like :officerName")
				.setString("officerName", officerName + "%").list();
	}

	@SuppressWarnings("unchecked")
	public List<Setting> getSettings(){
		return sessionFactory.getCurrentSession().createCriteria(Setting.class).list();
	}

	@Override
	public void storeSetting(Setting setting) {
		sessionFactory.getCurrentSession().saveOrUpdate(setting);				
	}

	@Override
	public void deleteSettings() {
		List<Setting> list = this.getSettings();
		for (Setting setting : list) {
			sessionFactory.getCurrentSession().delete(setting);
		}
	}

	@Override
	public void saveOrUpdateSettings(List<Setting> list) {
		for (Setting setting : list) {
			sessionFactory.getCurrentSession().saveOrUpdate(setting);
		}
	}

	@Override
	public BankAccount loadAccount(int accountId) {
		return (BankAccount) sessionFactory.getCurrentSession().load(BankAccount.class, accountId);
	}

	@Override
	public void deleteAccount(BankAccount account) {
		sessionFactory.getCurrentSession().delete(account);
	}
	
	@SuppressWarnings("unchecked")
	public Collection<Officer> listOfficers() {
		return sessionFactory.getCurrentSession().createQuery("from Officer").list();
	}

	@Override
	@SuppressWarnings("unchecked")
	public Collection<Customer> listCustomers() {
		return sessionFactory.getCurrentSession().createQuery("from Customer").list();
	}

	@Override
	@SuppressWarnings("unchecked")
	public Collection<Branch> listBranches() {
		return sessionFactory.getCurrentSession().createQuery("from Branch").list();
	}

	@Override
	public int getMaxAccountNumber() {
		return ((Integer) sessionFactory.getCurrentSession()
				.createQuery("Select max(account.accountNumber) from BankAccount account")
				.list().get(0)).intValue();
		 
	}

	@Override
	public int getMaxCustomerNumber() {
		return ((Integer) sessionFactory.getCurrentSession()
				.createQuery("Select max(customer.customerNo) from Customer customer")
				.list().get(0)).intValue();
		 
	}

	@Override
	public BankAccount loadAccountByAccountNo(int receiverAccountNo) {
		
		Query query = sessionFactory.getCurrentSession()
				.createQuery("from BankAccount account where account.accountNumber = :receiverAccountNo");
		query.setLong("receiverAccountNo", receiverAccountNo);
		//HibernateUtil.commitTransaction(); 
		return ((BankAccount) query.list().get(0));
	}
	



}
