package repo;
import java.util.*;
import model.Customer;
import model.Account;

import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepo {
	private List<Customer> customers;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}
	
	public CustomerRepo() {
		this.customers = new ArrayList<>();
		// Sample accounts (empty for now)
		List<Account> accounts1 = new ArrayList<>();
		accounts1.add(new Account(1, "Checking", 1000.0));
		accounts1.add(new Account(2, "Savings", 5000.0));
		
		List<Account> accounts2 = new ArrayList<>();
		accounts2.add(new Account(3, "Checking", 2000.0));
		
		// Sample customers
		Customer customer1 = new Customer(1, "Alice", accounts1);
		Customer customer2 = new Customer(2, "Bob", accounts2);
		Customer customer3 = new Customer(3, "Kevin");
		this.customers.add(customer1);
		this.customers.add(customer2);
		this.customers.add(customer3);
	}
	
	public List<Customer> getAllCustomers() {
		// TODO Auto-generated method stub
		return this.customers;
	}
	
	public void addCustomer(Customer customer) {
		this.customers.add(customer);
	}	
	
	public void removeCustomer(Customer customer) {
			this.customers.remove(customer);
	}
	
	public void updateCustomer(int id, Customer updatedCustomer) {
		for (Customer customer : customers) {
			if (customer.getId() == id) {
				customer.setName(updatedCustomer.getName());
				customer.setAccounts(updatedCustomer.getAccounts());
				return;
			}
		}
	}
}