import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("java", "джава");
        translator.addWord("is", "це");
        translator.addWord("a", "");
        translator.addWord("great", "чудова");
        translator.addWord("programming", "програмування");
        translator.addWord("language", "мова");

        System.out.print("Бажаєте додати нові слова до словника? (так/ні): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        while (choice.equals("так") || choice.equals("yes") || choice.equals("y")) {
            System.out.print("Введіть слово англійською: ");
            String eng = scanner.nextLine();

            System.out.print("Введіть переклад українською: ");
            String ukr = scanner.nextLine();

            translator.addWord(eng, ukr);
            System.out.println("Пару слів успішно додано!\n");

            System.out.print("Додати ще одне слово? (так/ні): ");
            choice = scanner.nextLine().trim().toLowerCase();
        }

        System.out.println("\nВведіть фразу англійською мовою для перекладу:");
        String inputPhrase = scanner.nextLine();

        String translatedPhrase = translator.translatePhrase(inputPhrase);
        System.out.println("\nПереклад українською:");
        System.out.println(translatedPhrase);

        scanner.close();
    }
}
