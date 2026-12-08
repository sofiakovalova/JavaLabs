import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerConfig.setup();
        LOGGER.info("Програму запущено");

        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(view);
        controller.run();

        LOGGER.info("Програму завершено");
    }
}
