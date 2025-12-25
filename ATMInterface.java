import java.util.*;

/* ---------- Authentication Module ---------- */
class Authentication {
    private final String userId = "user123";
    private final String pin = "1234";

    public boolean login(String uid, String enteredPin) {
        return userId.equals(uid) && pin.equals(enteredPin);
    }
}

/* ---------- User Account Module ---------- */
class Account {
    private double balance;
    private final List<String> transactionHistory = new ArrayList<>();

    public Account(double initialBalance) {
        balance = initialBalance;
        transactionHistory.add("Account created with balance: ₹" + balance);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount);
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient balance");
        }
        balance -= amount;
        transactionHistory.add("Withdrawn: ₹" + amount);
    }

    public void transfer(Account target, double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient balance for transfer");
        }
        balance -= amount;
        target.balance += amount;
        transactionHistory.add("Transferred ₹" + amount + " to another account");
    }

    public void showHistory() {
        System.out.println("---- Transaction History ----");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }
}

/* ---------- Main Controller Module ---------- */
public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Authentication auth = new Authentication();
        Account userAccount = new Account(5000);
        Account dummyAccount = new Account(3000);

        System.out.println("===== ATM INTERFACE =====");
        System.out.print("Enter User ID: ");
        String uid = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (!auth.login(uid, pin)) {
            System.out.println("Authentication Failed!");
            return;
        }

        System.out.println("Login Successful!");

        while (true) {
            System.out.println("\n1. Balance Inquiry");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Fund Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> System.out.println("Current Balance: ₹" + userAccount.getBalance());

                    case 2 -> {
                        System.out.print("Enter amount to withdraw: ");
                        double amt = sc.nextDouble();
                        userAccount.withdraw(amt);
                        System.out.println("Withdrawal Successful");
                    }

                    case 3 -> {
                        System.out.print("Enter amount to deposit: ");
                        double amt = sc.nextDouble();
                        userAccount.deposit(amt);
                        System.out.println("Deposit Successful");
                    }

                    case 4 -> {
                        System.out.print("Enter amount to transfer: ");
                        double amt = sc.nextDouble();
                        userAccount.transfer(dummyAccount, amt);
                        System.out.println("Transfer Successful");
                    }

                    case 5 -> userAccount.showHistory();

                    case 6 -> {
                        System.out.println("Thank you for using ATM");
                        return;
                    }

                    default -> System.out.println("Invalid Option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
