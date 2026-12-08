import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.Logger;

// view
class ShapeView {
    private static final Logger LOGGER = Logger.getLogger(ShapeView.class.getName());
    private static final String BUNDLE_NAME = "location.messages";

    private Scanner scanner = new Scanner(System.in);
    private ResourceBundle bundle;
    private Locale locale;

    public ShapeView(Locale locale) {
        setLocale(locale);
    }

    public void setLocale(Locale locale) {
        this.locale = locale;

        this.bundle = ResourceBundle.getBundle(BUNDLE_NAME, locale,
                ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_PROPERTIES));
        LOGGER.info("Завантажено ресурси для мови: " + locale.getLanguage());
    }

    public String msg(String key, Object... args) {
        String pattern = bundle.getString(key);
        if (args.length == 0) {
            return pattern;
        }
        return new MessageFormat(pattern, locale).format(args);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printKey(String key, Object... args) {
        System.out.println(msg(key, args));
    }

    public void printShapes(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            printKey("shapes.empty");
            return;
        }
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
        System.out.println("--------------------------------------------------");
    }

    public void printMenu() {
        printKey("menu.title");
        for (int i = 1; i <= 8; i++) {
            printKey("menu." + i);
        }
        printKey("menu.0");
        System.out.print(msg("menu.prompt"));
    }

    public void printLanguageMenu() {
        printKey("lang.title");
        printKey("lang.1");
        printKey("lang.2");
        printKey("lang.3");
        System.out.print(msg("lang.prompt"));
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public int readInt() {
        while (!scanner.hasNextInt()) {
            String wrong = scanner.next();
            LOGGER.warning("Некоректне введення: \"" + wrong + "\" не є цілим числом");
            System.out.print(msg("input.invalid"));
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
