package Banking;

public class Account {
    private double balance;
    
    public Account(double balance) {
        if (balance > 0.0) {
            this.balance = balance;
        } else{
            this.balance = 0.0;
        }
    }
    public double getBalance() {
        return balance;
    }
    
    public boolean deposit(double amt) {
        if (amt > 0.0) {
            this.balance += amt;
            return true;
        }
        return false;
    }
    
    public boolean withdraw(double amt) {
        if (amt <= this.balance) {
            this.balance -= amt;
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        
        Account acc = new Account(1000.0);
        System.out.println("Initial Balance: " + acc.getBalance());

        acc.deposit(500);
        System.out.println("After Deposit: " + acc.getBalance());

        acc.withdraw(300);
        System.out.println("After Withdrawal: " + acc.getBalance());
    }
}
