package Banking;
public class Customer {
    private String firstName;
    private String lastName;
    private Account account;

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
    public static void main(String[] args) {

        // Create customer
        Customer customer = new Customer("Kevin", "Kosuma");

        // Create account
        Account account = new Account(1000.0);

        // Assign account to customer
        customer.setAccount(account);

        // Display info
        System.out.println("Customer: " + customer.getFirstName() + " " + customer.getLastName());
        System.out.println("Balance: " + customer.getAccount().getBalance());

        // Test deposit
        customer.getAccount().deposit(500);
        System.out.println("After Deposit: " + customer.getAccount().getBalance());

        // Test withdraw
        customer.getAccount().withdraw(300);
        System.out.println("After Withdrawal: " + customer.getAccount().getBalance());
    }
}