package exception;

public class MyException extends Exception {
    public MyException() {
        super("Произошло MyException!");
    }

    // Конструктор с сообщением
    public MyException(String message) {
        super(message);
    }

    // Конструктор с сообщением и причиной (другим исключением) - обычно используется уже в catch
    // В try ловится какая-то ошибка, в catch перебрасывается дыльше уже наша новая ошибка
    public MyException(String message, Throwable cause) {
        super(message, cause);
    }
}
