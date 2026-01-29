package ATM;

import ATM.model.ATMMachine;
import ATM.model.Bank;
import ATM.model.User;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Bank SBI = new Bank("MyBank", 1_000_000L);
        Set<Bank> banks = new HashSet<>();
        banks.add(SBI);
        Bank IOB = new Bank("IOB", 100000L);
        User user = new User("NORMAL", 5_000L, banks);

        ATMMachine atm = new ATMMachine();
        atm.setBankName(IOB);
        atm.setLimit(100_000L);
        atm.setTotalBalance(50_000L);

        System.out.println("Initial User Balance: " + user.getBalance());
        System.out.println("ATM Balance: " + atm.getTotalBalance());

        atm.deposit(2_000, user);
        System.out.println("After Deposit User Balance: " + user.getBalance());

        atm.withdraw(2000, user);
        System.out.println("After Withdraw User Balance: " + user.getBalance());
        System.out.println("ATM Balance: " + atm.getTotalBalance());
        System.out.println("User Total Spent: " + user.getTotalSpent());


        System.out.println("-----------------------------------------");
        atm.withdraw(1000, user);
        System.out.println("Tax is " + user.getTaxAmount());
    }
}
