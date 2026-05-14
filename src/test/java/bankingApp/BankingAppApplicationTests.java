package bankingApp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import model.Customer;
import repo.AccountRepo;
import repo.CustomerRepo;
import model.Account;
import service.CustomerService;
import service.AccountService;

@SpringBootTest
class BankingAppApplicationTests {

	@Test
	void testGetCustomerbyId() {
		int testId = 2;
		
		List<Account> expectedAccount = new ArrayList<>();
		expectedAccount.add(new Account(3, "Checking", 2000.0));
		Customer expectedCustomer = new Customer(2, "Bob", expectedAccount);
		CustomerService customerService = new CustomerService(new CustomerRepo());	
		Customer actualCustomer = customerService.getCustomerById(testId);
		
//		System.out.println("Expected: " + expectedCustomer.toString());
//		System.out.println("Actual: " + actualCustomer.toString());
		assertEquals(expectedCustomer.getId(), actualCustomer.getId());
	
	}
	
	@Test
	void testGetCustomerbyIdNotFound() {
		int testId=33550336;
		List<Account> expectedAccount = new ArrayList<>();
		expectedAccount.add(new Account(3, "Checking", 2000.0));
		Customer expectedCustomer = new Customer(2, "Bob", expectedAccount);
		CustomerService customerService = new CustomerService(new CustomerRepo());	
		Customer actualCustomer = customerService.getCustomerById(testId);
		
		assertNotEquals(expectedCustomer, actualCustomer);
	}
	
	@Test
	void testGetAccountsByCustomerID() {
		int testId = 2;
		List<Account >expectedAccount = new ArrayList<>();
		expectedAccount.add(new Account(3, "Checking", 2000.0));
		
		AccountService accountService = new AccountService(new AccountRepo(), new CustomerService(new CustomerRepo()));	
		List<Account> actualAccount = accountService.getAccountsByCustomerId(testId);
		
		assertEquals(expectedAccount.size(), actualAccount.size());

		
		
		
	}

}
