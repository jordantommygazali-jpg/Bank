package Banking;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank("My Bank");

        int choice;

        do {
            System.out.println("\n==== BANK SYSTEM ====");
            System.out.println("1. Add Customer");
            System.out.println("2. Search Customer");
            System.out.println("3. Delete Customer");
            System.out.println("4. Display Customers");
            System.out.println("5. Create Account");
            System.out.println("6. Customer Login");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

case 1:
    System.out.print("First Name: ");
    String f = sc.nextLine();
    System.out.print("Last Name: ");
    String l = sc.nextLine();
    bank.addCustomer(f, l);
    System.out.println("Customer added.");
    break;

case 2:
    System.out.print("Enter First Name: ");
    String searchName = sc.nextLine();

    Customer found = bank.searchCustomer(searchName);

    if (found != null) {
        System.out.println("Customer Found:");
        System.out.println("Name: " + found.getFirstName() + " " + found.getLastName());

        if (found.getAccount() != null) {
            System.out.println("Balance: " + found.getAccount().getBalance());
        } else {
            System.out.println("No account assigned.");
        }
    } else {
        System.out.println("Customer not found.");
    }
    break;

case 3:
    System.out.print("Enter First Name to delete: ");
    if (bank.deleteCustomer(sc.nextLine())) {
        System.out.println("Customer deleted.");
    } else {
        System.out.println("Customer not found.");
    }
        break;

case 4:
bank.displayCustomers();
break;

case 5:
System.out.print("Enter Customer First Name: ");
Customer cust = bank.searchCustomer(sc.nextLine());

if (cust != null) {
    System.out.print("Initial Deposit: ");
    double bal = sc.nextDouble();
    cust.setAccount(new Account(bal));
    System.out.println("Account created.");
} else {
    System.out.println("Customer not found.");
}
    break;

case 6:
    System.out.print("Enter First Name: ");
    Customer customer = bank.searchCustomer(sc.nextLine());

    if (customer != null && customer.getAccount() != null) {
        customerMenu(sc, customer);
    } else {
        System.out.println("Customer or account not found.");
    }
        break;
}

        } while (choice != 0);

        System.out.println("System terminated.");
    }

    // CUSTOMER MENU
    public static void customerMenu(Scanner sc, Customer customer) {
        int option;

        do {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Balance Inquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            option = sc.nextInt();

            switch (option) {
                
case 1:
                    System.out.println("Balance: "
                            + customer.getAccount().getBalance());
                    break;

case 2:
                    System.out.print("Amount: ");
                    double dep = sc.nextDouble();
                    if (customer.getAccount().deposit(dep)) {
                        System.out.println("Deposit successful.");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

case 3:
                    System.out.print("Amount: ");
                    double wd = sc.nextDouble();
                    if (customer.getAccount().withdraw(wd)) {
                        System.out.println("Withdrawal successful.");
                    } else {
                        System.out.println("Insufficient funds.");
                    }
                    break;
            }

        } while (option != 0);
    }
}