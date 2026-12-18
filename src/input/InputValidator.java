package input;

import java.util.Scanner;

public class InputValidator {

    private final Scanner scanner = new Scanner(System.in);

    public int promptFileIndex(int max) {
        while (true) {
            System.out.print("Выберите файл (номер): ");
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= 1 && value <= max) return value;
            } catch (NumberFormatException ignored) {}
            System.out.println("Ошибка: введите число от 1 до " + max + ".");
        }
    }

    public String promptFormat() {
        System.out.println();
        System.out.println("Выберите формат вывода:");
        System.out.println("  1. txt");
        System.out.println("  2. md");
        while (true) {
            System.out.print("Ваш выбор (номер): ");
            String line = scanner.nextLine().trim();
            if ("1".equals(line)) return "txt";
            if ("2".equals(line)) return "md";
            System.out.println("Ошибка: введите 1 (txt) или 2 (md).");
        }
    }

    public boolean promptLineNumbers() {
        System.out.println();
        while (true) {
            System.out.print("Пронумеровать строки? (y/n): ");
            String line = scanner.nextLine().trim().toLowerCase();
            if ("y".equals(line)) return true;
            if ("n".equals(line)) return false;
            System.out.println("Ошибка: введите y или n.");
        }
    }

    public boolean promptContinue() {
        System.out.println();
        while (true) {
            System.out.print("Хотите сконвертировать ещё один файл? (y/n): ");
            String line = scanner.nextLine().trim().toLowerCase();
            if ("y".equals(line)) return true;
            if ("n".equals(line)) return false;
            System.out.println("Ошибка: введите y или n.");
        }
    }
}