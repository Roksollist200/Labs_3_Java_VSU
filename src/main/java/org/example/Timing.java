package org.example;

/**
 * Класс отвечающий за подсчет времени выполнения
 *Время измеряется с помощью метода System.nanoTime() и возвращается в микросекундах.
 */
public class Timing {
    private long start;
    private long finish;

    /**
     * Запускает таймер и
     * сохраняет значение в переменную start
     */
    public void start() {
        start = System.nanoTime();

    }

    /**
     * Останавливает таймер и
     * сохраняет текущее значени в переменную finish
     */
    public void finish() {
        finish = System.nanoTime();
    }

    /**
     *Возвращает результат, то есть время выполнения между finish и start
     * @return время выполнения операции в микросекундах
     */
    public long getDistanceMs(){
        return (finish - start)/1000;
    }
}
