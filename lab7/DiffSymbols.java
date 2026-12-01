import java.util.Arrays;
import java.util.Scanner;

public class DiffSymbols {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] inputWords;

        System.out.println("=== Пошук слів з унікальними символами ===");
        System.out.println("Оберіть джерело вхідних даних:");
        System.out.println("1 - Використати тестовий набір слів");
        System.out.println("2 - Ввести власний рядок слів з клавіатури");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("2")) {
            System.out.print("\nВведіть слова через пробіл: ");
            String line = scanner.nextLine().trim();
            inputWords = line.isEmpty() ? new String[0] : line.split("\\s+");
        } else {
            inputWords = new String[]{"hello", "world", "java", "unique", "kpi", "student", "Anna"};
        }

        System.out.println("\nВхідний масив слів: " + Arrays.toString(inputWords));

        String[] result = findWordsWithUniqueCharsLambda(inputWords);

        System.out.println("Слова, що складаються тільки з різних символів:");
        System.out.println(Arrays.toString(result));

        scanner.close();
    }

    public static String[] findWordsWithUniqueCharsLambda(String[] words) {
        if (words == null) {
            return new String[0];
        }

        return Arrays.stream(words)
                .filter(word -> word != null && !word.isEmpty())
                .filter(word -> word.toLowerCase().chars().distinct().count() == word.length())
                .toArray(String[]::new);
    }
}
