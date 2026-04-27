package Banking;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>();
    private String bankName;
    private static int numberOfCustomers;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public void addCustomer(String f, String l){
        customers.add(new Customer(f,l));
        numberOfCustomers++;
    }

    public int getNumberOfCustomers(){
        return numberOfCustomers;
    }

    public Customer getCustomer(int index){
        return customers.get(index);
    }

    public String getBankName() {
        return bankName;
    }

    public Customer searchCustomer(String firstName){
        for(Customer c : customers){
            if(c.getFirstName().equalsIgnoreCase(firstName)){
                return c;
            }
        }
        return null;
    }

    public boolean deleteCustomer(String firstName){
        for(Customer c : customers){
            if(c.getFirstName().equalsIgnoreCase(firstName)){
                customers.remove(c);
                numberOfCustomers--;
                return true;
            }
        }
        return false;
    }

    public void displayCustomers(){
        for(Customer c : customers){
            System.out.println(c.getFirstName() + " " + c.getLastName());
        }
    }
        public static void main(String[] args) {

        Bank bank = new Bank("ABC Bank");

        System.out.println("Bank Name: " + bank.getBankName());

        // Add Customers
        bank.addCustomer("John", "Doe");
        bank.addCustomer("Jane", "Smith");

        System.out.println("\nAll Customers:");
        bank.displayCustomers();

        // Search Customer
        Customer found = bank.searchCustomer("John");
        if(found != null){
            System.out.println("\nCustomer Found: " + found.getFirstName());
        }

        // Delete Customer
        bank.deleteCustomer("Jane");

        System.out.println("\nAfter Deletion:");
        bank.displayCustomers();
    }
}

