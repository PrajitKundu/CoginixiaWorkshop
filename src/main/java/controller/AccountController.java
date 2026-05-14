package controller;
import java.util.*;
import service.AccountService;
import model.Account;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class AccountController {
	private AccountService accountService;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public AccountController() {
		super();
	}
	
	@Autowired
	public AccountController(AccountService accountService) {
		super();
		this.accountService = accountService;
	}
	
	@GetMapping("/accounts")
	public List<Account> getAllAccounts() {
		return accountService.getAllAccounts();
	}
	
	@GetMapping("/accounts/customer/{customerId}")
	public List<Account> getAccountsByCustomerId(@PathVariable int customerId) {
		return accountService.getAccountsByCustomerId(customerId);
	}
	
	@GetMapping("/accounts/premium")
	public List<Account> getPremiumAccounts() {
		return accountService.getPremiumAccounts();
	}
	
	@GetMapping("/accounts/{id}")
	public model.Account getAccountById(@PathVariable int id) {
		return accountService.getAccountById(id);
	}

}
