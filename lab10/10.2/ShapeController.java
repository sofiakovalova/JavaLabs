import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

// controller
class ShapeController {
    private static final Logger LOGGER = Logger.getLogger(ShapeController.class.getName());

    private Shape[] shapes;
    private ShapeView view;

    public ShapeController(ShapeView view) {
        this.view = view;
        this.shapes = generateShapes(10);
    }

    private Shape[] generateShapes(int size) {
        Shape[] generated = new Shape[size];
        String[] colors = {"Red", "Blue", "Green", "Yellow", "Black", "White"};
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            String color = colors[random.nextInt(colors.length)];
            int type = random.nextInt(3);
            switch (type) {
                case 0:
                    generated[i] = new Rectangle(color, 2 + random.nextDouble() * 8, 2 + random.nextDouble() * 8);
                    break;
                case 1:
                    generated[i] = new Triangle(color, 2 + random.nextDouble() * 8, 2 + random.nextDouble() * 8);
                    break;
                case 2:
                    generated[i] = new Circle(color, 2 + random.nextDouble() * 8);
                    break;
            }
            LOGGER.finer("Згенеровано фігуру №" + (i + 1) + ": " + generated[i]);
        }
        LOGGER.fine("Згенеровано випадковий набір з " + size + " фігур");
        return generated;
    }

    public void run() {
        LOGGER.info("Запуск головного меню");
        boolean running = true;
        while (running) {
            view.printMenu();
            int choice = view.readInt();
            LOGGER.info("Обрано пункт меню: " + choice);

            switch (choice) {
                case 1:
                    view.printMessage("\n=== Поточний набір фігур ===");
                    view.printShapes(shapes);
                    break;
                case 2:
                    double total = calculateTotalArea();
                    LOGGER.fine("Обчислено загальну площу: " + total);
                    view.printMessage("Сумарна площа всіх фігур: " + String.format("%.2f", total));
                    break;
                case 3:
                    double circles = calculateAreaByType(Circle.class);
                    LOGGER.fine("Обчислено площу кіл: " + circles);
                    view.printMessage("Сумарна площа всіх Кіл (Circle): " + String.format("%.2f", circles));
                    break;
                case 4:
                    view.printMessage("\n=== Впорядкування за збільшенням площі ===");
                    Arrays.sort(shapes, new AreaComparator());
                    LOGGER.fine("Масив відсортовано за площею");
                    view.printShapes(shapes);
                    break;
                case 5:
                    view.printMessage("\n=== Впорядкування за кольором ===");
                    Arrays.sort(shapes, new ColorComparator());
                    LOGGER.fine("Масив відсортовано за кольором");
                    view.printShapes(shapes);
                    break;
                case 6:
                    saveToFile();
                    break;
                case 7:
                    loadFromFile();
                    break;
                case 0:
                    running = false;
                    view.printMessage("Завершення роботи.");
                    break;
                default:
                    LOGGER.warning("Невідома команда меню: " + choice);
                    view.printMessage("Невідома команда. Спробуйте ще раз.");
            }
        }
        LOGGER.info("Вихід з головного меню");
    }

    private void saveToFile() {
        String filename = view.readString("Введіть шлях/ім'я файлу для збереження (наприклад, shapes.dat): ");
        try {
            ShapeFileManager.saveShapesToFile(shapes, filename);
            view.printMessage("Дані успішно збережено у файл: " + filename);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Помилка збереження у файл " + filename, e);
            view.printMessage("Помилка під час збереження у файл: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        String filename = view.readString("Введіть шлях/ім'я файлу для зчитування: ");
        try {
            this.shapes = ShapeFileManager.readShapesFromFile(filename);
            view.printMessage("Дані успішно завантажено з файлу: " + filename);
        } catch (FileNotFoundException e) {
            LOGGER.severe("Файл не знайдено: " + filename);
            view.printMessage("Помилка: Файл не знайдено!");
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Невідомий клас під час десеріалізації", e);
            view.printMessage("Помилка: Не вдалося розпізнати структуру даних (клас не знайдено).");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Помилка читання файлу " + filename, e);
            view.printMessage("Помилка під час читання файлу: " + e.getMessage());
        }
    }

    private double calculateTotalArea() {
        double sum = 0;
        for (Shape shape : shapes) {
            sum += shape.calcArea();
        }
        return sum;
    }

    private double calculateAreaByType(Class<?> type) {
        double sum = 0;
        for (Shape shape : shapes) {
            if (type.isInstance(shape)) {
                sum += shape.calcArea();
            }
        }
        return sum;
    }
}
