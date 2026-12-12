package org.techhub.org.ATMCashWithdrawalSystem;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BankATMMain{

    public static void main(String[] args)
    {
        ApplicationContext context =
            new ClassPathXmlApplicationContext("AtmBank.xml");

        ATM atm = context.getBean("atm", ATM.class);

        atm.withdrawCash(1001, 20007236);

        ((ClassPathXmlApplicationContext) context).close();
    }
}