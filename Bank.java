package Banking;


import java.util.HashMap;

    public class Bank {

        private HashMap<Integer, Account> accounts = new HashMap<>();

        public void addAccount(Account account) {
            accounts.put(account.getAccountNumber(), account);
            System.out.println("Account created successfully.");
        }

        public Account getAccount(int accNo) {
            return accounts.get(accNo);
        }

        public void displayAllAccounts() {
            for (Account acc : accounts.values()) {
                acc.displayAccount();
                System.out.println("-----------------------");
            }
        }
    }


