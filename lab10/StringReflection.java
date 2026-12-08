import java.lang.reflect.Field;
import java.util.Scanner;

public class StringReflection {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            Field valueField = String.class.getDeclaredField("value");
            System.out.println("Тип закритого поля String.value: " + valueField.getType().getSimpleName());

            System.out.println("\n=== 1. Рядок, створений як строковий літерал ===");
            String literal = "Hello, World!";
            String sameLiteral = "Hello, World!"; // посилається на той самий об'єкт у пулі рядків
            System.out.println("До зміни:    literal = \"" + literal + "\"");

            String newValue = chooseNewValue(scanner, "Java Reflection!");
            changeString(literal, newValue);

            System.out.println("Після зміни: literal = \"" + literal + "\"");
            System.out.println("Інша змінна з тим самим літералом: sameLiteral = \"" + sameLiteral + "\"");
            System.out.println("literal == sameLiteral: " + (literal == sameLiteral));

            System.out.println("\n=== 2. Рядок, введений з клавіатури ===");
            System.out.print("Введіть рядок: ");
            String input = scanner.nextLine();
            System.out.println("До зміни:    input = \"" + input + "\"");

            newValue = chooseNewValue(scanner, "Змінено рефлексією");
            changeString(input, newValue);

            System.out.println("Після зміни: input = \"" + input + "\"");
            System.out.println("Довжина рядка після зміни: " + input.length());

        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Помилка доступу до поля класу String: " + e);
        } catch (RuntimeException e) {
            System.err.println("Помилка: " + e.getMessage());
            System.err.println("Запустіть програму з параметром VM: --add-opens java.base/java.lang=ALL-UNNAMED");
        } finally {
            scanner.close();
        }
    }

    private static String chooseNewValue(Scanner scanner, String defaultValue) {
        System.out.println("Оберіть спосіб задання нового значення:");
        System.out.println("1 - програмно (\"" + defaultValue + "\")");
        System.out.println("2 - ввести з клавіатури");
        System.out.print("Ваш вибір: ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("2")) {
            System.out.print("Введіть нове значення: ");
            return scanner.nextLine();
        }
        return defaultValue;
    }


    public static void changeString(String target, String newValue)
            throws NoSuchFieldException, IllegalAccessException {

        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);

        Object newArray = valueField.get(newValue);
        if (newArray instanceof char[]) {
            valueField.set(target, ((char[]) newArray).clone());
        } else if (newArray instanceof byte[]) {
            valueField.set(target, ((byte[]) newArray).clone());

            Field coderField = String.class.getDeclaredField("coder");
            coderField.setAccessible(true);
            coderField.setByte(target, coderField.getByte(newValue));
        }

        Field hashField = String.class.getDeclaredField("hash");
        hashField.setAccessible(true);
        hashField.setInt(target, 0);
        try {
            Field hashIsZeroField = String.class.getDeclaredField("hashIsZero"); // Java 13+
            hashIsZeroField.setAccessible(true);
            hashIsZeroField.setBoolean(target, false);
        } catch (NoSuchFieldException ignored) {
        }
    }
}
