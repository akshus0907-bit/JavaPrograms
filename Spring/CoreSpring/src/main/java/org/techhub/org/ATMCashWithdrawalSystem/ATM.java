package org.techhub.org.ATMCashWithdrawalSystem;

public class ATM {
	private BankAccount account;
	private double amcash=5000;
	public ATM(BankAccount account) {
		this.account=account;
	}
	public void withdrawCash(long accountnumber,double amount) {
		System.out.println("\n===============ATM Trensaction===================");
		if(accountnumber!=account.getAccountNumber()) {
			System.out.println("invalid  account number");
			return;
			
		}
		if(account.getBalance()<=0) {
			System.out.println("invalid withdrawl amount");
			return ;
		}
		if(amount>account.getBalance()) {
			System.out.println("Transaction faild");
			System.out.println("insufficient account balance");
			return;
		}
		if(amount>accountnumber) {
			System.out.println("Transaction faild");
			System.out.println("Insufficient cash in ATM");
			return;
		}
		account.withdraw(amount);
		accountnumber=(long) (accountnumber-amount);
		System.out.println("Transaction Successful!");
        System.out.println("Account Holder: "
                           + account.getAccountHolderName());

        System.out.println("Withdrawn Amount: " + amount);

        System.out.println("Remaining Account Balance: "
                           + account.getBalance());

        System.out.println("Remaining ATM Cash: " + accountnumber);
    }

	}
	