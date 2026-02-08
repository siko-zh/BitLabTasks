package Module_3.Week_3.Generics.Task8;


import java.util.ArrayList;
import java.util.List;

public class Bank<T extends BankAccount> {
    private List<T> accounts = new ArrayList<>();

    public Bank(List<T> accounts) {
        this.accounts = accounts;
    }

    public Bank() {
    }

    void addAccount(T account){
        accounts.add(account);
    }

    void removeAccount(String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if(accounts.get(i).getAccountNumber().equals(accountNumber)) {
                accounts.remove(accounts.get(i));
            }
        }
    }

    T getAccount(String accountNumber) {
        T needAccount = null;
        for (BankAccount account : accounts) {
            if(account.getAccountNumber().equals(accountNumber)) {
                needAccount = accounts.get(accounts.indexOf(account));
            }
        }
        return needAccount;
    }
}