# Практическая работа №6 — коллекции и работа с файлами

Выполнены задания **вариант 2** из обоих разделов исходного PDF.

## Состав работы

1. **LinkedListCollectionsDemo.java** — демонстрация коллекции `LinkedList`: добавление элементов в начало и конец, вставка по индексу, получение первого и последнего элементов, поиск, удаление и перебор списка.
2. **FileReadDisplay.java** — чтение текстового файла и вывод его содержимого в консоль с кодировкой UTF-8.
3. **src/main/resources/notes.txt** — пример исходного текстового файла для чтения.

## Требования

- JDK 17 или новее.
- Внешние библиотеки не требуются.

## Запуск из корня проекта

Компиляция:

```bash
javac -encoding UTF-8 -d out src/main/java/ru/me4tatelb3495/pr6/LinkedListCollectionsDemo.java src/main/java/ru/me4tatelb3495/pr6/FileReadDisplay.java
```

Демонстрация LinkedList:

```bash
java -cp out ru.me4tatelb3495.pr6.LinkedListCollectionsDemo
```

Чтение файла (путь можно передать аргументом):

```bash
java -cp out ru.me4tatelb3495.pr6.FileReadDisplay
java -cp out ru.me4tatelb3495.pr6.FileReadDisplay src/main/resources/notes.txt
```

Если файл не найден или недоступен, программа выводит понятное сообщение об ошибке.
