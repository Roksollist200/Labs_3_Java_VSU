package org.example;

import java.util.List;

/**
 * Класс для работы измерения времен выполнения различных операций
 * со списками в микросекундах
 */
public class TestTimerList {
    Timing timer = new Timing();

    /**
     * Измеряет время добавления элементов в начало списка
     * @param list список, для которого считаются операции
     * @param operations количество операций добавления
     * @return время выполнения в микросекундах
     */
    public long testAddFirst(List<Integer> list, int operations) {
        timer.start();
        for (int i = 0; i < operations; ++i) {
            addByIndex(list, 0, i);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время добавления элементов в конец списка
     * @param list список, для которого считаются операции
     * @param operations количество операций добавления
     * @return время выполнения в микросекундах
     */
    public long addLast(List<Integer> list, int operations) {
        timer.start();
        for (int i = 0; i < operations; i++) {
            addByIndex(list, list.size(), i);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время добавления элементов по указанному индексу
     * @param list список, для которого считаются операции
     * @param operations количество операций добавления
     * @param index индекс, по которому добавляется элемент
     * @return время выполнения в микросекундах
     */
    public long testAddByIndex(List<Integer> list, int operations, int index) {
        if (list.isEmpty()) {
            addList(list, operations);

        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            addByIndex(list, index, i);
        }
        timer.finish();
        return timer.getDistanceMs();

    }

    /**
     * Измеряет время удаления элементов из начала списка
     * @param list список, для которого считаются операции
     * @param operations количество операций удаления
     * @return время выполнения в микросекундах
     */
    public long testDeleteFirst(List<Integer> list, int operations) {
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            list.remove(0); // удаляем последний элемент
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время удаления элементов из конца списка
     * @param list список, для которого считаются операции
     * @param operations количество операций удаления
     * @return время выполнения в микросекундах
     */
    public long testDeleteLast(List<Integer> list, int operations) {
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            list.remove(list.size() - 1);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время удаления элементов по индексу
     * @param list список, для которого считаются операции
     * @param operations количество операций удаления
     * @param index индекс, по которому удаляется элемент
     * @return  время выполнения в микросекундах
     */
    public long testDeleteByIndex(List<Integer> list, int operations, int index) {
        if (index < 0 || index > list.size() + 1) {
            throw new IndexOutOfBoundsException("Невалидный индекс");
        }
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            list.remove(index);

        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время получения элемента с начала списка
     * @param list список, для которого считаются операции
     * @param operations количество операций для получения
     * @return время выполнения в микросекундах
     */
    public long testGetFirst(List<Integer> list, int operations) {
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            list.get(0);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время получения элемента с конца списка
     * @param list список, для которого считаются операции
     * @param operations количество операций для получения
     * @return время выполнения в микросекундах
     */
    public long testGetLast(List<Integer> list, int operations) {
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            list.get(list.size()-1);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время получения элемента с конца списка
     * @param list список, для которого считаются операции
     * @param operations количество операций для получения
     * @param index  индекс элемента
     * @return время выполнения в микросекундах
     */
    public long testGetByIndex(List<Integer> list, int operations, int index){
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            getByIndex(list, index);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     * Измеряет время изменения элемента по указанному индексу
     * @param list  список, для которого считаются операции
     * @param operations количество операций для получения
     * @param index индекс элемента для изменения
     * @param value новое значение
     * @return время выполнения в микросекундах
     */
    public long testSetByIndex(List<Integer> list, int operations, int index, int value){
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        for (int i = 0; i < operations; i++) {
            setByIndex(list, index, value);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    /**
     *  Измеряет время очистки списка
     * @param list список, для которого считаются операции
     * @param operations количество операций для получения
     * @return время выполнения в микросекундах
     */
    public long testClear(List<Integer> list, int operations) {
        if (list.isEmpty()) {
            addList(list, operations);
        }
        timer.start();
        list.clear();
        timer.finish();
        return timer.getDistanceMs();
    }

    private void addList(List<Integer> list, int operations) {
        if (list.isEmpty()) {
            for (int i = 0; i < operations; i++) {
                list.add(i);
            }
        }
    }

    private void addByIndex(List<Integer> list, int index, int value) {
        if (index < 0 || index > list.size()) {
            throw new IndexOutOfBoundsException("Невалидный индекс");
        }
        list.add(index, value);
    }

    private long getByIndex(List<Integer> list, int index){
        if (index < 0 || index > list.size()) {
            throw new IndexOutOfBoundsException("Невалидный индекс");
        }
        return list.get(index);
    }

    private void setByIndex(List<Integer> list, int index, int value) {
        if(index < 0 || index >= list.size()) throw new IndexOutOfBoundsException("Невалидный индекс");
        list.set(index, value);
    }


}
