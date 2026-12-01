
package BankApplication;

public class BankApplication {

    private String customername;
    private String customeraddress;
    private long phonenumber;
    private double balance;

    public BankApplication(String customername,
                           String customeraddress,
                           long phonenumber,
                           double balance) {

        this.customername = customername;
        this.customeraddress = customeraddress;
        this.phonenumber = phonenumber;
        this.balance = balance;

        System.out.println("Account created successfully!");
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;

            System.out.println("Deposit successful!");
            System.out.println("Available balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;

            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: " + balance);
        }
    }

    public void showBalance() {
        System.out.println("Your balance is: " + balance);
    }
}
