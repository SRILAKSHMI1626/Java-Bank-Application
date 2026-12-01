
package javaBankApplication;

public class BankApplication {

    String customername;
    String customeraddress;
    long phonenumber;
    double balance;

    
    public BankApplication(String customername,
                           String customeraddress,
                           long phonenumber,
                           double balance) {

        this.customername = customername;
        this.customeraddress = customeraddress;
        this.phonenumber = phonenumber;
        this.balance = balance;

        System.out.println("Account created successfully....");
    }

   
    public void deposite(double amount) {

        if(amount > 0) {

            balance = balance + amount;

            System.out.println("Deposit success, available balance: " + balance);
        }
        else {
            System.out.println("Invalid deposit amount");
        }
    }

    
    public void withdrawe(double amount) {

        if(amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if(amount > balance) {
            System.out.println("Insufficient funds");
        }
        else {

            balance = balance - amount;

            System.out.println("Withdrawal successful, remaining balance: " + balance);
        }
    }

    
    public void showbalance() {

        System.out.println("Your balance is " + balance);
    }
}
