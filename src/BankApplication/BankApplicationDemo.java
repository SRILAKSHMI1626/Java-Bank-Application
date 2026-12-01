
package BankApplication;

import java.util.Scanner;

public class BankApplicationDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer name:");
        String name = sc.nextLine();

        System.out.println("Enter customer address:");
        String address = sc.nextLine();

        System.out.println("Enter phone number:");
        long phone = sc.nextLong();

        System.out.println("Enter initial deposit balance:");
        double balance = sc.nextDouble();

        BankApplication bnk =
            new BankApplication(name, address, phone, balance);

        int option = 0;

        while (option != 4) {

            System.out.println("\n----- Banking Menu -----");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");

            System.out.println("Enter your option:");
            option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.println("Enter withdrawal amount:");
                    double withdrawAmount = sc.nextDouble();
                    bnk.withdraw(withdrawAmount);
                    break;

                case 2:
                    System.out.println("Enter deposit amount:");
                    double depositAmount = sc.nextDouble();
                    bnk.deposit(depositAmount);
                    break;

                case 3:
                    bnk.showBalance();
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
