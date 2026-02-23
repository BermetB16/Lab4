package bankAccaunt;

public class AccountMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        System.out.println("Initial balance: " + account.getBalance());

        account.deposit(500);
        System.out.println("After refiling balance: " + account.getBalance());

        account.withdraw(300);
        System.out.println("After taking money from balance: " + account.getBalance());
    }
}
