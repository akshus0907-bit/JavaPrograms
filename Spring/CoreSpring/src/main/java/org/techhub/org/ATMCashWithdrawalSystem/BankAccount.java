package org.techhub.org.ATMCashWithdrawalSystem;

public class BankAccount
{
    private long accountNumber;
    private String accountHolderName;
    private double balance;
	

    public BankAccount(long accountNumber,
                       String accountHolderName,
                       double balance)
    {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public long getAccountNumber()
    {
        return accountNumber;
    }

    public String getAccountHolderName()
    {
        return accountHolderName;
    }

    public double getBalance()
    {
        return balance;
    }

    public void withdraw(double amount)
    {
        balance = balance - amount;
    }

    public void displayAccountDetails()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Available Balance: " + balance);
    }
}