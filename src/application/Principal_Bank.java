package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Account;
import model.exceptions.InsufficientBalanceException;
import model.exceptions.WithdrawalLimitExceededException;

public class Principal_Bank {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter account data");
		System.out.printf("Number: ");
		int number= sc.nextInt();
		System.out.printf("Holder: ");
		sc.nextLine();
		String holder = sc.nextLine();
		System.out.printf("Initial Balance: ");
		double balance= sc.nextDouble();
		System.out.printf("Withdraw Limit: ");
		double withdrawLimit= sc.nextDouble();
		
		Account account= new Account(number, holder, balance, withdrawLimit);
		
		System.out.println();
		try {
			System.out.printf("Enter amount for withdraw: ");
			double amount= sc.nextDouble();
			
			account.withdraw(amount);
			
			System.out.println("New balance : "+ String.format("%.2f",account.getBalance()));
		}
		catch(WithdrawalLimitExceededException e){
			System.out.println(e.getMessage());
			
		}
		catch(InsufficientBalanceException e ) {
			System.out.println(e.getMessage());
		}
		
		
		
		
		
		
		
		
		sc.close();
	}

}
