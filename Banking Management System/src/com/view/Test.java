package com.view;

import java.util.Scanner;

import com.controller.BankingManagementSystem;

public class Test {

	public static void main(String[] args) {
		Scanner obj =new Scanner(System.in);
		BankingManagementSystem bms=new BankingManagementSystem();
		int choice=0;
		
		while(true) {
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("*******************     Welcome to Banking Management System     ***************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("**************************       1.Create Customer     *************************************");
			 System.out.println("**************************       2.Create Account      *************************************");
			 System.out.println("**************************       3.Deposit Account     *************************************");
			 System.out.println("**************************       4.Withdraw Account    *************************************");
			 System.out.println("**************************       5.Chech Balance       *************************************");
			 System.out.println("**************************       6.View Account        *************************************");
			 System.out.println("**************************       7.Exit                *************************************");
			 System.out.println("********************************************************************************************");
			 System.out.println("********************************************************************************************");
			 
			 choice=obj.nextInt();
			 
			 switch(choice) {
			 
			 case 1:
				 System.out.println("Enter Customer id");
				 String id=obj.next();
				 System.out.println("Enter Customer Name");
				 String name=obj.next();
				 bms.createCustomer(id,name);
				 break;
			 case 2:
				 System.out.println("Enter Account type: Savings/Current");
				 String acc_type=obj.next();
				 System.out.println("Enter Account Number");
				 String acc_number=obj.next();
				 System.out.println("Enter Customer Id");
				 String cus_id=obj.next();
				 System.out.println("Enter Initial Balance");
				 double balance=obj.nextDouble();
				 bms.createCustomer(acc_type,acc_number,cus_id,balance);
			 		
			 
				 break;
			 case 3:
				 System.out.println("Enter Account Number");
				 String dep_acc_number=obj.next();
				 System.out.println("Enter Amount");
				 double dep_amount=obj.nextDouble();
				 bms.deposit(dep_acc_number,dep_amount);
				 break;
			 case 4:
				 System.out.println("Enter Account Number");
				 String wd_acc_number=obj.next();
				 System.out.println("Enter Amount");
				 double wd_amount=obj.nextDouble();
				 bms.withdraw(wd_acc_number,wd_amount);
				 break;
			 case 5:
				 System.out.println("Enter Account Number");
				 String chk_acc_number=obj.next();
				 bms.checkBalance(chk_acc_number);
				 break;
			 case 6:
				 bms.viewAccounts();
				 break;
			 case 7:
				 System.exit(0);
				 break;
			 default:
				System.out.println("Please Enter Valid Choice");
			 }
		}
		
		
	}

}
