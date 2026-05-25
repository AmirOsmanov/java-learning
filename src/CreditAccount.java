// extends = "наследуется от"
// CreditAccount ЯВЛЯЕТСЯ BankAccount, только с доп. возможностью
public class CreditAccount extends BankAccount {

    // своё поле — только у кредитного счёта
    private final double creditLimit;

    public CreditAccount(String owner, double balance, double creditLimit) {
        // super(...) — вызываем конструктор РОДИТЕЛЯ (BankAccount)
        // это обязательно должна быть первая строка конструктора
        super(owner, balance);
        this.creditLimit = creditLimit;
    }

    // @Override — говорим Java: "переопределяю метод родителя"
    // без аннотации тоже сработает, но с ней компилятор поймает опечатку
    @Override
    public void withdraw(double amount) {
        // getBalance() — метод родителя, balance у нас private там
        if (getBalance() - amount < -creditLimit) {
            System.out.println("Превышен кредитный лимит");
        }
        // super.withdraw() — вызываем ОРИГИНАЛЬНЫЙ метод родителя
        super.withdraw(amount);
    }
}