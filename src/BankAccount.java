public class BankAccount {

    private final String owner;   // final = нельзя изменить после создания
    private       double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner   = owner;
        this.balance = initialBalance;
    }

    // положить деньги — с проверкой
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть > 0");
        }
        balance += amount;
    }

    // снять деньги — с проверкой
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalStateException("Недостаточно средств");
        }
        balance -= amount;
    }

    // геттеры — только чтение, изменить нельзя
    public double getBalance() { return balance; }
    public String getOwner()   { return owner;   }
}