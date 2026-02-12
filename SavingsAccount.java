package Banking;

public class SavingsAccount extends Account {

        private static final double INTEREST_RATE = 0.04;

        public SavingsAccount(int accNo, String name, double balance) {
            super(accNo, name, balance);
        }

        @Override
        public void calculateInterest() {
            double interest = balance * INTEREST_RATE;
            balance += interest;
            System.out.println("Interest added: ₹" + interest);
        }
    }


