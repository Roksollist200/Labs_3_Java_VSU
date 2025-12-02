package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int operations = 10000;

        TestTimerList tester = new TestTimerList();

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        String[] operationsNames = {
                "Добавление в начало", "Добавление в конец", "Добавление по индексу", "Удаление из начала", "Удаление из конца", "Удаление по индексу",
                "Получение элемента из начала", "Получение элемента по индексу", "Получение элемента из конца",
                "Изменение элемента по индексу", "Очистка списка"
        };

        String tableRowPattern = "%-50s | %-15s | %-15s| %-10s%n";

        // Заголовок таблицы
        System.out.printf(tableRowPattern, "Операция", "ArrayList (мкс)", "LinkedList (мкс)", "Количество операций");
        System.out.println("---------------------------------------------------------------");

        // Добавляем данные для каждого теста
        System.out.printf(tableRowPattern,
                operationsNames[0],
                tester.testAddFirst(new ArrayList<>(arrayList), operations),
                tester.testAddFirst(new LinkedList<>(linkedList), operations),
                operations);

        System.out.printf(tableRowPattern,
                operationsNames[1],
                tester.addLast(new ArrayList<>(arrayList), operations),
                tester.addLast(new LinkedList<>(linkedList), operations),
                operations);

        System.out.printf(tableRowPattern,
                operationsNames[2],
                tester.testAddByIndex(new ArrayList<>(arrayList), operations, 0),
                tester.testAddByIndex(new LinkedList<>(linkedList), operations, 0),
                operations);

        System.out.printf(tableRowPattern,
                operationsNames[3],
                tester.testDeleteFirst(new ArrayList<>(arrayList), operations),
                tester.testDeleteFirst(new LinkedList<>(linkedList), operations),operations);

        System.out.printf(tableRowPattern,
                operationsNames[4],
                tester.testDeleteLast(new ArrayList<>(arrayList), operations),
                tester.testDeleteLast(new LinkedList<>(linkedList), operations),operations);;

        System.out.printf(tableRowPattern,
                operationsNames[5],
                tester.testDeleteByIndex(new ArrayList<>(arrayList), operations, 0),
                tester.testDeleteByIndex(new LinkedList<>(linkedList), operations, 0),operations);

        System.out.printf(tableRowPattern,
                operationsNames[6],
                tester.testGetFirst(new ArrayList<>(arrayList), operations),
                tester.testGetFirst(new LinkedList<>(linkedList), operations),operations);

        System.out.printf(tableRowPattern,
                operationsNames[7],
                tester.testGetByIndex(new ArrayList<>(arrayList), operations, 0),
                tester.testGetByIndex(new LinkedList<>(linkedList), operations, 0),operations);

        System.out.printf(tableRowPattern,
                operationsNames[8],
                tester.testGetLast(new ArrayList<>(arrayList), operations),
                tester.testGetLast(new LinkedList<>(linkedList), operations),operations);

        System.out.printf(tableRowPattern,
                operationsNames[9],
                tester.testSetByIndex(new ArrayList<>(arrayList), operations, 0, 123),
                tester.testSetByIndex(new LinkedList<>(linkedList), operations, 0, 123),operations);

        System.out.printf(tableRowPattern,
                operationsNames[10],
                tester.testClear(new ArrayList<>(arrayList), operations),
                tester.testClear(new LinkedList<>(linkedList), operations),operations);
    }
}

