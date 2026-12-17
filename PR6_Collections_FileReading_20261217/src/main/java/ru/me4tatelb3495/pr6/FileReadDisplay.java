package ru.me4tatelb3495.pr6;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Практическая работа №6, вариант 2.
 * Чтение информации из текстового файла и вывод ее на экран.
 */
public class FileReadDisplay {

    public static void main(String[] args) {
        Path filePath = args.length > 0
                ? Path.of(args[0])
                : Path.of("src", "main", "resources", "notes.txt");

        if (!Files.exists(filePath)) {
            System.out.println("Файл не найден: " + filePath.toAbsolutePath());
            System.out.println("Проверьте путь к файлу или передайте его аргументом командной строки.");
            return;
        }

        System.out.println("Содержимое файла " + filePath + ":");
        System.out.println("----------------------------------------");

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            boolean hasContent = false;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                hasContent = true;
            }

            if (!hasContent) {
                System.out.println("Файл пуст.");
            }
        } catch (IOException exception) {
            System.out.println("Не удалось прочитать файл: " + exception.getMessage());
        }
    }
}
