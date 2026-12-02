import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        String userText = inputString();

        int choice = readFunctionChoice();
        String result;

        if (choice == 1) {
            result = reverseString(userText);
        } else {
            result = reverseWords(userText);
        }

        System.out.println("Початкова строка: " + userText);
        System.out.println("Результат: " + result);
    }

    // Функція 1: введення строки з перевіркою (мінімум 2 слова, кожне слово >= 3 символів)
    public static String inputString() {
        while (true) {
            System.out.print("Введіть строку (мінімум 2 слова, кожне слово не менше 3 символів): ");
            String input = SCANNER.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Помилка: строка не може бути порожньою. Спробуйте ще раз.");
                continue;
            }

            String[] words = input.split("\\s+");
            if (words.length < 2) {
                System.out.println("Помилка: строка має містити хоча б 2 слова. Спробуйте ще раз.");
                continue;
            }

            boolean allWordsValid = true;
            for (String word : words) {
                if (word.length() < 3) {
                    allWordsValid = false;
                    break;
                }
            }

            if (!allWordsValid) {
                System.out.println("Помилка: кожне слово має складатися мінімум з 3 символів. Спробуйте ще раз.");
                continue;
            }

            return input;
        }
    }

    // Функція 2: повертає повністю перевернуту строку
    public static String reverseString(String text) {
        if (text == null) {
            return "";
        }

        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    // Функція 3: перевертає кожне слово окремо, зберігаючи порядок слів
    public static String reverseWords(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        StringBuilder currentWord = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isWhitespace(ch)) {
                if (currentWord.length() > 0) {
                    result.append(reverseString(currentWord.toString()));
                    currentWord.setLength(0);
                }
                result.append(ch);
            } else {
                currentWord.append(ch);
            }
        }

        if (currentWord.length() > 0) {
            result.append(reverseString(currentWord.toString()));
        }

        return result.toString();
    }

    // Допоміжна функція для вибору дії користувачем
    private static int readFunctionChoice() {
        while (true) {
            System.out.println("\nОберіть функцію:");
            System.out.println("1 - Перевернути всю строку");
            System.out.println("2 - Перевернути кожне слово в строці (порядок слів не змінюється)");
            System.out.print("Ваш вибір (1 або 2): ");

            String choice = SCANNER.nextLine().trim();
            if (choice.equals("1")) {
                return 1;
            } else if (choice.equals("2")) {
                return 2;
            } else {
                System.out.println("Помилка: введіть 1 або 2.");
            }
        }
    }
}
