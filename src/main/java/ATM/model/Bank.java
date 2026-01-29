package ATM.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bank {

    private String bankName;
    private Long totalAmount;

    public Bank(String bankName, Long totalAmount) {
        this.bankName = bankName;
        this.totalAmount = totalAmount;
    }
}
