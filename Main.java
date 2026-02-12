package Banking;


import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            Bank bank = new Bank();
            int choice;

            do {
                System.out.println("\n===== BANK MENU =====");
                System.out.println("1. Create Savings Account");
                System.out.println("2. Create Current Account");
                System.out.println("3. Deposit");
                System.out.println("4. Withdraw");
                System.out.println("5. Calculate Interest");
                System.out.println("6. Display All Accounts");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Account No: ");
                        int sAccNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String sName = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double sBal = sc.nextDouble();

                        bank.addAccount(new SavingsAccount(sAccNo, sName, sBal));
                        break;

                    case 2:
                        System.out.print("Enter Account No: ");
                        int cAccNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String cName = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double cBal = sc.nextDouble();

                        bank.addAccount(new CurrentAccount(cAccNo, cName, cBal));
                        break;

                    case 3:
                        System.out.print("Enter Account No: ");
                        int dAcc = sc.nextInt();
                        Account dAccount = bank.getAccount(dAcc);
                        if (dAccount != null) {
                            System.out.print("Enter amount: ");
                            double amount = sc.nextDouble();
                            dAccount.deposit(amount);
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Account No: ");
                        int wAcc = sc.nextInt();
                        Account wAccount = bank.getAccount(wAcc);
                        if (wAccount != null) {
                            System.out.print("Enter amount: ");
                            double amount = sc.nextDouble();
                            wAccount.withdraw(amount);
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Account No: ");
                        int iAcc = sc.nextInt();
                        Account iAccount = bank.getAccount(iAcc);
                        if (iAccount != null) {
                            iAccount.calculateInterest();
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 6:
                        bank.displayAllAccounts();
                        break;

                    case 7:
                        System.out.println("Thank you for using Banking System!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 7);

            sc.close();
        }
    }
