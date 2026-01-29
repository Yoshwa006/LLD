package ATM.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ATMMachine {

    private Bank bankName;
    private Long limit;        // max cash ATM can hold
    private Long totalBalance; // current cash in ATM

    public boolean deposit(long money, User user) {
        if (money <= 0) return false;

        if (totalBalance + money <= limit) {
            totalBalance += money;
            user.setBalance(user.getBalance() + money);
            return true;
        }
        return false;
    }

    public boolean withdraw(long money, User user) {
        if (money <= 0) return false;
        if(!user.getBanks().contains(this.bankName)){
            double tax = (int) (money * 0.010);
            user.setTaxAmount(tax + user.getTaxAmount());
        }
        if (user.getBalance()-user.getTaxAmount() >= money && totalBalance >= money) {

            user.setBalance(user.getBalance() - money);
            user.setTotalSpent(user.getTotalSpent() + money);
            totalBalance -= money;
            return true;
        }
        return false;
    }
}
