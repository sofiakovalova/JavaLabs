import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.logging.Logger;

class ShapeFileManager {
    private static final Logger LOGGER = Logger.getLogger(ShapeFileManager.class.getName());

    public static void saveShapesToFile(Shape[] shapes, String filePath) throws IOException {
        LOGGER.fine("Початок серіалізації " + shapes.length + " фігур у файл " + filePath);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(shapes);
        }
        LOGGER.info("Збережено " + shapes.length + " фігур у файл " + filePath);
    }

    public static Shape[] readShapesFromFile(String filePath) throws IOException, ClassNotFoundException {
        LOGGER.fine("Початок десеріалізації з файлу " + filePath);
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Shape[] shapes = (Shape[]) ois.readObject();
            LOGGER.info("Завантажено " + shapes.length + " фігур з файлу " + filePath);
            return shapes;
        }
    }
}
