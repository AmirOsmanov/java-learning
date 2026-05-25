// abstract = нельзя создать объект этого класса напрямую
// new Notification(...) — ошибка компиляции
public abstract class Notification {

    protected final String recipient; // protected — видно наследникам
    protected final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message   = message;
    }

    // ШАБЛОННЫЙ МЕТОД — алгоритм зафиксирован здесь
    // шаги 1, 3 реализованы, шаг 2 — на наследнике
    public final void send() {
        validate();    // шаг 1: проверка данных
        deliver();     // шаг 2: ОТПРАВКА — каждый делает по-своему
        logSent();     // шаг 3: запись в лог
    }

    // abstract = "дыра" в классе — наследник ОБЯЗАН заполнить
    protected abstract void deliver();

    private void validate() {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Получатель не указан");
        }
    }

    private void logSent() {
        System.out.println("[LOG] Отправлено → " + recipient);
    }
}