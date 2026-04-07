package ua.edu.sumdu.j2se.pr3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Клас для обробки файлового введення/виведення.
 */
public class FileProcessor {

    private NumberConverter converter;

    /**
     * Конструктор ініціалізує конвертер чисел.
     */
    public FileProcessor() {
        this.converter = new NumberConverter();
    }

    /**
     * Читає числа з файлу, конвертує їх та записує результат у вихідний файл і консоль.
     * Використовується для Частини 1 (просте зчитування).
     *
     * @param inputFileName  ім'я вхідного файлу
     * @param outputFileName ім'я вихідного файлу
     * @param append         чи додавати дані у файл (true) чи перезаписувати (false)
     */
    public void processSimpleFile(String inputFileName, String outputFileName, boolean append) {
        try (Scanner scanner = new Scanner(new File(inputFileName));
             FileWriter writer = new FileWriter(outputFileName, append)) {

            System.out.println("--- Обробка файлу: " + inputFileName + " ---");
            writer.write("--- Обробка файлу: " + inputFileName + " ---\n");

            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    int number = scanner.nextInt();
                    String textResult = converter.convert(number);
                    String outputLine = number + " -> " + textResult;
                    
                    System.out.println(outputLine);
                    writer.write(outputLine + "\n");
                } else {
                    String badData = scanner.next();
                    System.out.println("Помилка: некоректні дані '" + badData + "'");
                    writer.write("Помилка: некоректні дані '" + badData + "'\n");
                }
            }
            System.out.println();
            writer.write("\n");

        } catch (IOException e) {
            System.out.println("Помилка роботи з файлами: " + e.getMessage());
        }
    }

    /**
     * Читає файл з наборами даних, де перший рядок вказує кількість наборів.
     * Використовується для Частини 2.
     *
     * @param configFileName ім'я конфігураційного файлу
     * @param outputFileName ім'я вихідного файлу
     */
    public void processConfigFile(String configFileName, String outputFileName) {
        try (Scanner scanner = new Scanner(new File(configFileName));
             FileWriter writer = new FileWriter(outputFileName, true)) { // true - дописувати у файл

            System.out.println("--- Обробка файлу: " + configFileName + " ---");
            writer.write("--- Обробка файлу: " + configFileName + " ---\n");

            if (!scanner.hasNextInt()) {
                System.out.println("Помилка: конфігураційний файл порожній або не містить кількості наборів.");
                return;
            }

            int count = scanner.nextInt();
            System.out.println("Очікувана кількість наборів (чисел): " + count);
            writer.write("Очікувана кількість наборів (чисел): " + count + "\n");

            int processed = 0;
            while (scanner.hasNext() && processed < count) {
                if (scanner.hasNextInt()) {
                    int number = scanner.nextInt();
                    String textResult = converter.convert(number);
                    String outputLine = number + " -> " + textResult;
                    
                    System.out.println(outputLine);
                    writer.write(outputLine + "\n");
                    processed++;
                } else {
                    scanner.next(); // Пропускаємо сміття
                }
            }

            if (processed < count) {
                System.out.println("Увага: у файлі менше даних, ніж заявлено в першому рядку.");
                writer.write("Увага: у файлі менше даних, ніж заявлено в першому рядку.\n");
            }
            System.out.println();
            writer.write("\n");

        } catch (IOException e) {
            System.out.println("Помилка роботи з конфігураційним файлом: " + e.getMessage());
        }
    }
}