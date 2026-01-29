package ATM.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class User {

    private String userType; // NORMAL / VIP
    private Long balance;
    private Long totalSpent;
    private Set<Bank> banks;
    private double taxAmount;

    public User(String userType, Long balance, Set<Bank> banks) {
        this.userType = userType;
        this.balance = balance;
        this.totalSpent = 0L;
        this.banks = banks;
        this.taxAmount = 0L;
    }

    public void getTax(){
        System.out.println("Tax amount is : " + this.taxAmount);
    }
}
