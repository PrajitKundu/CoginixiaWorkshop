package controller;
import java.util.*;
import service.CustomerService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class CustomerController {
	private CustomerService customerService;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public CustomerController() {
		super();
	}
	
	@Autowired
	public CustomerController(CustomerService customerService) {
		super();
		this.customerService = customerService;
	}
	
	@GetMapping("/customers")
	public List<model.Customer> getAllCustomers() {
		return customerService.getAllCustomers();
	}
	
	@GetMapping("/customers/{id}")
	public model.Customer getCustomerById(@PathVariable int id) {
		return customerService.getCustomerById(id);
	}
	
	@DeleteMapping("/customers/{id}")
	public ResponseEntity<Void> removeCustomer(int id) {
		customerService.removeCustomer(id);
		return ResponseEntity.noContent().build();
	}

}