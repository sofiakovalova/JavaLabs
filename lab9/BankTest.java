import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class BankTest {
    private static final int ACCOUNTS_COUNT = 200;
    private static final int THREADS_COUNT = 5000;
    private static final int TRANSFERS_PER_THREAD = 10;
    private static final int MAX_INITIAL_BALANCE = 10_000;
    private static final int MAX_TRANSFER_AMOUNT = 2_000;

    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        Account[] accounts = new Account[ACCOUNTS_COUNT];
        Random random = new Random();

        for (int i = 0; i < ACCOUNTS_COUNT; i++) {
            accounts[i] = new Account(i, random.nextInt(MAX_INITIAL_BALANCE + 1));
        }

        long totalBefore = bank.getTotalBalance(accounts);
        System.out.println("=== Тестування методу Bank.transfer() ===");
        System.out.println("Кількість рахунків: " + ACCOUNTS_COUNT);
        System.out.println("Кількість потоків: " + THREADS_COUNT
                + " (по " + TRANSFERS_PER_THREAD + " переказів у кожному)");
        System.out.println("Приклад рахунків: " + accounts[0] + ", " + accounts[1] + ", " + accounts[2]);
        System.out.println("Загальна сума ДО переказів:    " + totalBefore);

        AtomicInteger successful = new AtomicInteger();
        AtomicInteger rejected = new AtomicInteger();

        Thread[] threads = new Thread[THREADS_COUNT];
        long start = System.currentTimeMillis();

        for (int i = 0; i < THREADS_COUNT; i++) {
            threads[i] = new Thread(() -> {
                ThreadLocalRandom rnd = ThreadLocalRandom.current();
                for (int j = 0; j < TRANSFERS_PER_THREAD; j++) {
                    Account from = accounts[rnd.nextInt(ACCOUNTS_COUNT)];
                    Account to = accounts[rnd.nextInt(ACCOUNTS_COUNT)];
                    int amount = rnd.nextInt(1, MAX_TRANSFER_AMOUNT + 1);

                    if (bank.transfer(from, to, amount)) {
                        successful.incrementAndGet();
                    } else {
                        rejected.incrementAndGet();
                    }
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }
        long duration = System.currentTimeMillis() - start;

        long totalAfter = bank.getTotalBalance(accounts);
        int negative = 0;
        for (Account account : accounts) {
            if (account.getBalance() < 0) {
                negative++;
            }
        }

        System.out.println("\nУспішних переказів:   " + successful.get());
        System.out.println("Відхилених переказів: " + rejected.get()
                + " (недостатньо коштів або той самий рахунок)");
        System.out.println("Рахунків з від'ємним балансом: " + negative);
        System.out.println("Час виконання: " + duration + " мс");
        System.out.println("Приклад рахунків: " + accounts[0] + ", " + accounts[1] + ", " + accounts[2]);
        System.out.println("Загальна сума ПІСЛЯ переказів: " + totalAfter);

        if (totalBefore == totalAfter) {
            System.out.println("\nРЕЗУЛЬТАТ: суми збігаються - перекази виконано коректно.");
        } else {
            System.out.println("\nРЕЗУЛЬТАТ: ПОМИЛКА! Суми не збігаються.");
        }
    }
}
