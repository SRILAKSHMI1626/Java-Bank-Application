
package javaBankApplication;

import java.util.*;

public class BankApplicationDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Enter address:");
        String address = sc.nextLine();

        System.out.println("Enter phone number:");
        long phone = sc.nextLong();

        System.out.println("Enter your initial deposit balance:");
        double balance = sc.nextDouble();

        BankApplication bnk =
            new BankApplication(name, address, phone, balance);

        int opsion = 0;

        while(opsion != 4) {

            System.out.println("------ Select an option from below ------");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");

            System.out.println("Enter your option [1-4]:");

            opsion = sc.nextInt();

            switch(opsion) {

                case 1:
                    System.out.println("Enter withdrawal amount:");

                    double withdrawAmount = sc.nextDouble();

                    bnk.withdrawe(withdrawAmount);
                    break;

                case 2:
                    System.out.println("Enter deposit amount:");

                    double deposite = sc.nextDouble();

                    bnk.deposite(deposite);
                    break;

                case 3:
                    bnk.showbalance();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }

        sc.close();
    }
}
