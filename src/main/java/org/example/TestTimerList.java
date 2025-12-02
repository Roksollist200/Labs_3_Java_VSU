package org.example;

import java.util.List;

public class TestTimerList {
    Timing timer = new Timing();

    public long testAddFirst(List<Integer> list, int operations) {
        timer.start();
        for (int i = 0; i < operations; ++i) {
            addByIndex(list, 0, i);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

    public long addLast(List<Integer> list, int operations) {
        timer.start();
        for (int i = 0; i < operations; i++) {
            addByIndex(list, list.size(), i);
        }
        timer.finish();
        return timer.getDistanceMs();
    }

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
