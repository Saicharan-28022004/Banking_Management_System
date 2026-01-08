package com.controller;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import com.module.Account;
import com.module.CurrentAccount;
import com.module.Customer;
import com.module.SavingsAccount;

public class BankingManagementSystem {
	Map<String, Customer> customers=new LinkedHashMap<String, Customer>();
	Map<String, Account> accounts=new LinkedHashMap<String, Account>();
	
	public void createCustomer(String id, String name) {
		if(customers.containsKey(id)) {
			System.out.println("Customer Already Exist");
		}else {
			Customer obj=new Customer(id,name);
			customers.put(id, obj);
			System.out.println("Customer created Successfully.........");
			System.out.println();
		}
			
		
		
	}

	public void createCustomer(String acc_type, String acc_number, String cus_id, double balance) {
		if(customers.containsKey(cus_id)) {
			if(accounts.containsKey(acc_number)) {
				System.err.println("Account Number Already Exist");
			}else {
				if(acc_type.equalsIgnoreCase("Savings")){
					Customer obj=customers.get(cus_id);
					Account account=new SavingsAccount(acc_number,obj, balance);
					accounts.put(acc_number, account);
					System.out.println("Savings Account Created Successfully");
				}else if(acc_type.equalsIgnoreCase("Current")){
					Customer obj=customers.get(cus_id);
					Account account=new CurrentAccount(acc_number,obj, balance);
					accounts.put(acc_number, account);
					System.out.println("Current Account Created Successfully");
				}else { 
					System.err.println("Invalid Account type");
				}
			}
		}else {
			System.err.println("Customer not Exist...............");
		}
		
	}

	public void deposit(String dep_acc_number, double dep_amount) {
		if(accounts.containsKey(dep_acc_number)) {
			Account account=accounts.get(dep_acc_number);
			account.deposit(dep_amount);
			System.out.println("Amount Deposited Successfully.........");
			checkBalance(dep_acc_number);
		}else {
			System.err.println("Invalid Account Number");
		}
		
	}

	public void withdraw(String wd_acc_number, double wd_amount) {
		if(accounts.containsKey(wd_acc_number)) {
			Account account=accounts.get(wd_acc_number);
			account.withdraw(wd_amount);
			System.out.println("Amount Withdraw Successfully.........");
			checkBalance(wd_acc_number);
		}else {
			System.err.println("Invalid Account Number");
		}
		
	}

	public void checkBalance(String chk_acc_number) {
		if(accounts.containsKey(chk_acc_number)) {
			Account account=accounts.get(chk_acc_number);
			System.out.println("Account Balance: "+account.getBalance());
		}else {
			System.err.println("Invalid Account Number");
		}
		
	}

	public void viewAccounts() {
		Collection<Account> accs=accounts.values();
		for(Account obj: accs) {
			System.out.println(obj);
		}
		
	}
	
	
	
	
}
