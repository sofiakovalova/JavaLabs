import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.*;

public class ParallelMonteCarloPi {
    private static final long TOTAL_ITERATIONS = 1_000_000_000L;

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Помилка: вкажіть кількість потоків як перший аргумент командного рядка.");
            System.err.println("Приклад запуску: java ParallelMonteCarloPi 8");
            return;
        }

        int numThreads;
        try {
            numThreads = Integer.parseInt(args[0]);
            if (numThreads <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.err.println("Помилка: кількість потоків має бути додатним цілим числом.");
            return;
        }

        long startTime = System.nanoTime();

        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        List<Future<Long>> futures = new ArrayList<>();

        long iterationsPerThread = TOTAL_ITERATIONS / numThreads;
        long remainder = TOTAL_ITERATIONS % numThreads;

        for (int i = 0; i < numThreads; i++) {
            long iterations = iterationsPerThread + (i == 0 ? remainder : 0);
            futures.add(executor.submit(new MonteCarloTask(iterations)));
        }

        long totalInsideCircle = 0;
        try {
            for (Future<Long> future : futures) {
                totalInsideCircle += future.get();
            }
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Помилка під час виконання потоків: " + e.getMessage());
            executor.shutdownNow();
            return;
        }

        executor.shutdown();

        double pi = 4.0 * totalInsideCircle / TOTAL_ITERATIONS;

        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;

        System.out.printf(Locale.US, "PI is %.5f%n", pi);
        System.out.printf("THREADS %d%n", numThreads);
        System.out.printf(Locale.US, "ITERATIONS %,d%n", TOTAL_ITERATIONS);
        System.out.printf(Locale.US, "TIME %.2fms%n", durationMs);
    }

    private static class MonteCarloTask implements Callable<Long> {
        private final long iterations;

        public MonteCarloTask(long iterations) {
            this.iterations = iterations;
        }

        @Override
        public Long call() {
            long insideCircle = 0;
            ThreadLocalRandom random = ThreadLocalRandom.current();

            for (long i = 0; i < iterations; i++) {
                double x = random.nextDouble();
                double y = random.nextDouble();
                if (x * x + y * y <= 1.0) {
                    insideCircle++;
                }
            }
            return insideCircle;
        }
    }
}

