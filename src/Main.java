import exception.MyException;

public class Main {
    static void checkName(String name) throws MyException {
        if (name.isEmpty()) {
            throw new MyException();
        }
        System.out.println("Имя пользователя корректно!");
    }

    static void checkLegalAge(int age) throws MyException{
        if(age < 18){
            throw new MyException("Возраст должен быть не менее 18 лет!");
        }
        System.out.println("Возраст подходит.");
    }

    public static void main(String[] args){
        // Дефолтный c-tor
        try{
            checkName("");
        }catch (MyException e){
            System.out.println("Ошибка: " + e.getMessage());
        }

        // C-tor от String
        try {
            checkLegalAge(15);
        } catch (MyException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // C-tor с причиной
        try {
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                throw new MyException("Ошибка при вычислении!", e);
            }
        } catch (MyException e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Причина ошибки: " + e.getCause());
        }
    } 


}
