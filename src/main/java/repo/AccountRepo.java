package repo;

import java.util.*;
import model.Account;
import model.Customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
//import repo.CustomerRepo;

@Repository
public class AccountRepo {
	private List<Account> accounts;
	private CustomerRepo customerRepo;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public AccountRepo() {
		super();
		this.accounts = new ArrayList<>();
	}
	
	@Autowired
	public AccountRepo(CustomerRepo customerRepo) {
		super();
		this.accounts = new ArrayList<>();
		this.customerRepo = customerRepo;
		
		for(Customer customer : customerRepo.getAllCustomers()) {
			if (customer.getAccounts() != null) {
				addAccount(customer.getAccounts());
			}
		}
		
		accounts.add(new Account(4, "Checking", 15000.0));
		accounts.add(new Account(5, "Savings", 8000.0));
	}
	
	public List<Account> getAllAccounts() {
		return accounts;
	}
	
	
	public void addAccount(Account account) {
		this.accounts.add(account);
	}
	
	public void addAccount(List<Account> accounts) {
		this.accounts.addAll(accounts);
	}
	
	public void removeAccount(Account account) {
			// TODO Also remove the account from the associated customer with updateCustomer
			this.accounts.remove(account);
		
	}

}
