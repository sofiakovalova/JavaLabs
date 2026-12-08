import java.util.concurrent.ThreadLocalRandom;

public class ProducerConsumer {
    private static final int PRODUCERS_COUNT = 5;
    private static final int TRANSLATORS_COUNT = 2;
    private static final int MESSAGES_TO_PRINT = 100;
    private static final int BUFFER_CAPACITY = 10;

    public static void main(String[] args) throws InterruptedException {
        RingBuffer<String> firstBuffer = new RingBuffer<>(BUFFER_CAPACITY);
        RingBuffer<String> secondBuffer = new RingBuffer<>(BUFFER_CAPACITY);

        for (int i = 1; i <= PRODUCERS_COUNT; i++) {
            final int threadNumber = i;
            Thread producer = new Thread(() -> {
                int messageNumber = 0;
                try {
                    while (true) {
                        messageNumber++;
                        firstBuffer.put("Потік № " + threadNumber
                                + " згенерував повідомлення " + messageNumber);
                        Thread.sleep(ThreadLocalRandom.current().nextInt(5, 30));
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Producer-" + threadNumber);
            producer.setDaemon(true);
            producer.start();
        }

        for (int i = 1; i <= TRANSLATORS_COUNT; i++) {
            final int threadNumber = PRODUCERS_COUNT + i; // номери 6 і 7
            Thread translator = new Thread(() -> {
                try {
                    while (true) {
                        String message = firstBuffer.take();
                        secondBuffer.put("Потік № " + threadNumber
                                + " переклав повідомлення «" + message + "»");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Translator-" + threadNumber);
            translator.setDaemon(true);
            translator.start();
        }

        System.out.println("=== Читання " + MESSAGES_TO_PRINT + " повідомлень з другого буфера ===");
        for (int i = 1; i <= MESSAGES_TO_PRINT; i++) {
            String message = secondBuffer.take();
            System.out.printf("%3d. %s%n", i, message);
        }

        System.out.println("=== Основний потік завершив роботу. Потоки-демони зупиняються разом із програмою ===");
    }
}
