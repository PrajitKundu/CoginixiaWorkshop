package service;

import java.util.*;
import model.Customer;
import repo.CustomerRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

	private CustomerRepo customerRepo;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public CustomerService() {
		super();
	}
	
	@Autowired
	public CustomerService(CustomerRepo customerRepo) {
		super();
		this.customerRepo = customerRepo;
	}
	
	public List<Customer> getAllCustomers() {
		return customerRepo.getAllCustomers();
	}
	
	public Customer getCustomerById(int id) {
		for (Customer customer : customerRepo.getAllCustomers()) {
			if (customer.getId() == id) {
				return customer;
			}
		}
		
		return null;
	}
	
	public void removeCustomer(int id) {
		Customer customerToRemove = getCustomerById(id);
		customerRepo.removeCustomer(customerToRemove);
	}

}