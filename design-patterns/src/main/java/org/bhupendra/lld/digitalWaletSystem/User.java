package org.bhupendra.lld.digitalWaletSystem;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;


@Getter
public class User {
    private String id;
    private String name;
    private String email;
    private String password;
    private List<Account> accounts;
    private List<PaymentMethod> paymentMethods;

    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.accounts = new ArrayList<>();
        paymentMethods = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public void addPaymentMethod(PaymentMethod paymentMethod) {
        paymentMethods.add(paymentMethod);
    }

    public void removePaymentMethod(PaymentMethod paymentMethod) {
        paymentMethods.remove(paymentMethod);
    }
}
