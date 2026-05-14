package service;
import java.util.*;
import repo.AccountRepo;
import model.Account;
import model.Customer;
import service.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
	private AccountRepo accountRepo;
	private CustomerService customerService;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}
	
	public AccountService() {
		super();
	}
	
	@Autowired
	public AccountService(AccountRepo accountRepo, CustomerService customerService) {
		super();
		this.accountRepo = accountRepo;
		this.customerService = customerService;
	}
	
	public List<Account> getAllAccounts() {
		return accountRepo.getAllAccounts();
	}
	
	public List<Account> getAccountsByCustomerId(int customerId) {
		Customer customer = customerService.getCustomerById(customerId);
		if (customer != null) {
			return customer.getAccounts();
		}
		return null;
	}
	
	public List<Account> getPremiumAccounts() {
		List<Account> premiumAccounts = new ArrayList<>();
		for (Account account : accountRepo.getAllAccounts()) {
			if (account.getBalance() > 10000) {
				premiumAccounts.add(account);
			}
		}
		return premiumAccounts;	
	}
	
	public Account getAccountById(int accountId) {
		for (Account account : accountRepo.getAllAccounts()) {
			if (account.getId() == accountId) {
				return account;
			}
		}
		return null;
	}

}
