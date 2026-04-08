package org.bhupendra.lld.digitalWaletSystem;


import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DigitalWallet {
    private static DigitalWallet instance;
    private Map<String, User> users;

    public DigitalWallet() {
        users = new HashMap<>();
    }

    public synchronized static DigitalWallet getInstance() {
        if (instance == null) {
            instance = new DigitalWallet();
        }
        return instance;
    }

    public void registerUser(User user) {
        if (users.containsKey(user.getId())) {
            System.out.println("User with id " + user.getId() + " already exists");
            return;
        }
        users.put(user.getId(), user);
    }

    public Transaction transferFunds(User from, User to, double amount) {
        if (!users.containsKey(from.getId())) {
            System.out.println("User with id " + from.getId() + " does not exist");
            return null;
        }
        if (!users.containsKey(to.getId())) {
            System.out.println("User with id " + to.getId() + " does not exist");
            return null;
        }

        Account fromAccount=from.getAccounts().getFirst(); // taking first account, could have taken account also in input
        Account toAccount=to.getAccounts().getFirst();

        Double convertedAmount=CurrencyConvertor.getConvertedAmount(fromAccount.getCurrency(), toAccount.getCurrency(), amount);

        Transaction transaction = new Transaction(UUID.randomUUID().toString(),fromAccount,toAccount,convertedAmount,fromAccount.getCurrency());

        //make transaction atomic

        if(fromAccount.debit(amount)){
            toAccount.credit(convertedAmount);
            transaction.markSuccess();
        }else{
            transaction.markFailure();
        }

        fromAccount.addTransaction(transaction);
        toAccount.addTransaction(transaction);
        return transaction;
    }

    public boolean makePayment(User user, double amount,PaymentMethod paymentMethod) {
            if (paymentMethod.process()) {
                Account account=user.getAccounts().getFirst();
                account.debit(amount);
                System.out.printf("Payment successful of %s via method: %s", amount, paymentMethod.getClass().getSimpleName());
                return true;
            }
        System.out.println("All payment methods failed.");
        return false;
    }

}
