
public class Main {
    public static void main(String[] args) {
        BankAccount   acc    = new BankAccount("Иван",  1000.0);
        CreditAccount credit = new CreditAccount("Мария", 500.0, 10000.0);

        acc.withdraw(1500);    // IllegalStateException — нет денег
        credit.withdraw(1500); // ок — уходим в минус, но в рамках лимита

        // метод deposit() не переопределяли — он берётся от BankAccount
        credit.deposit(200);   // работает как у обычного счёта

    }
}