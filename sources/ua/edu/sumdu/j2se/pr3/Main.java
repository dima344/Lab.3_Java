package ua.edu.sumdu.j2se.pr3;

/**
 * Головний клас програми. Виконує запуск методів обробки файлів.
 */
public class Main {
    public static void main(String[] args) {
        FileProcessor processor = new FileProcessor();
        
        String outputFile = "output.txt";

        // Виконання Частини 1
        processor.processSimpleFile("input.txt", outputFile, false);

        // Виконання Частини 2
        processor.processConfigFile("config.txt", outputFile);
        
        System.out.println("Готово! Результати збережено у файл " + outputFile);
    }
}