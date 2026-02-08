package Module_2.Week_4.Interface.Task6;

public class BankApplication implements BankApplicationInterface{
    private String name;
    private Account[] accounts = new Account[1000];
    private int sizeOfAccounts = 0;

    public BankApplication(String name) {
        this.name = name;
    }

    public BankApplication() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void addAccount(Account a) {
        accounts[sizeOfAccounts] = a;
        sizeOfAccounts++;
    }

    @Override
    public void printAccounts() {
        for (int i = 0; i < sizeOfAccounts; i++) {
            System.out.println(accounts[i].toString());
        }
    }

    @Override
    public Account getMaxBalance() {
        Account maxBalanceAcc = new Account();
        for (int i = 0; i < sizeOfAccounts; i++) {
            if(maxBalanceAcc.getBalance() < accounts[i].getBalance()) {
                maxBalanceAcc = accounts[i];
            }
        }
        return maxBalanceAcc;
    }
}
