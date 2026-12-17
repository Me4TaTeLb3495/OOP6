package ru.me4tatelb3495.pr6;

import java.util.LinkedList;

/**
 * Практическая работа №6, вариант 2.
 * Демонстрация основных операций с коллекцией LinkedList.
 */
public class LinkedListCollectionsDemo {

    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();

        // Добавление элементов в список.
        tasks.add("Подготовить данные");
        tasks.add("Проверить результат");
        tasks.addFirst("Получить задание");
        tasks.addLast("Сохранить отчет");
        tasks.add(2, "Выполнить расчеты");

        System.out.println("Исходный список:");
        printTasks(tasks);

        // Получение элементов и размера коллекции.
        System.out.println("\nКоличество элементов: " + tasks.size());
        System.out.println("Первый элемент: " + tasks.getFirst());
        System.out.println("Последний элемент: " + tasks.getLast());

        // Поиск элемента.
        String searchValue = "Выполнить расчеты";
        System.out.println("\nСодержится ли элемент \"" + searchValue + "\"? "
                + tasks.contains(searchValue));

        // Удаление элементов с обоих концов.
        String removedFirst = tasks.removeFirst();
        String removedLast = tasks.removeLast();
        System.out.println("\nУдален первый элемент: " + removedFirst);
        System.out.println("Удален последний элемент: " + removedLast);

        // Изменение элемента по индексу.
        if (!tasks.isEmpty()) {
            tasks.set(0, "Получить и изучить задание");
        }

        System.out.println("\nСписок после изменений:");
        printTasks(tasks);
    }

    private static void printTasks(LinkedList<String> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }

        int number = 1;
        for (String task : tasks) {
            System.out.println(number++ + ". " + task);
        }
    }
}
