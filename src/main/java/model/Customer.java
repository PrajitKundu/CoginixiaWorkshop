package model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "name", "accounts"})
public class Customer {
	private int id;
	private String name;
	private List<Account> accounts;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public Customer() {
		super();
	}
	
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
		this.accounts = new ArrayList<>();
	}
	
	public Customer(int id, String name, List<Account> accounts) {
		super();
		this.id = id;
		this.name = name;
		this.accounts = accounts;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Account> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}

	@Override
	public String toString() {
		String output = "Customer [id=" + id + ", name=" + name + ", accounts=[";
		if (accounts != null) {
			for (Account account : accounts) {
				output += account.toString() + ", ";
			}
		}
		return output + "]]";
	}

	
}