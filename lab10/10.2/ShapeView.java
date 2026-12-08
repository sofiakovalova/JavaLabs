import java.util.Scanner;
import java.util.logging.Logger;

// view
class ShapeView {
    private static final Logger LOGGER = Logger.getLogger(ShapeView.class.getName());
    private Scanner scanner = new Scanner(System.in);

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printShapes(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            System.out.println("Масив фігур порожній.");
            return;
        }
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
        System.out.println("--------------------------------------------------");
    }

    public void printMenu() {
        System.out.println("\n========== МЕНЮ ==========");
        System.out.println("1. Відобразити поточний набір фігур");
        System.out.println("2. Обчислити загальну площу");
        System.out.println("3. Обчислити площу за типом (Circle)");
        System.out.println("4. Сортувати за зростанням площі");
        System.out.println("5. Сортувати за кольором");
        System.out.println("6. Зберегти набір фігур у файл");
        System.out.println("7. Завантажити набір фігур з файлу");
        System.out.println("0. Вихід");
        System.out.print("Оберіть опцію: ");
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public int readInt() {
        while (!scanner.hasNextInt()) {
            String wrong = scanner.next();
            LOGGER.warning("Некоректне введення: \"" + wrong + "\" не є цілим числом");
            System.out.print("Некоректне введення! Введіть ціле число: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
