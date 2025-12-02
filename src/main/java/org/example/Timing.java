package org.example;

public class Timing {
    private long start;
    private long finish;

    public void start() {
        start = System.nanoTime();

    }

    public void finish() {
        finish = System.nanoTime();
    }

    public long getDistanceMs(){
        return (finish - start)/1000;
    }
}
