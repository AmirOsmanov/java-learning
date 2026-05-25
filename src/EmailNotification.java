public class EmailNotification extends Notification {

    public EmailNotification(String email, String message) {
        super(email, message); // передаём родителю
    }

    // реализуем ТОЛЬКО свою часть — deliver()
    // validate() и logSent() уже есть в родителе, не трогаем
    @Override
    protected void deliver() {
        System.out.println("Отправляю email на: " + recipient);
        // здесь был бы реальный код отправки email
    }
}