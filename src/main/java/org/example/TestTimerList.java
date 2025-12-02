package org.example;

import java.util.List;

public class TestTImerArrayList {
    public long testAdd(List<Integer> arrayList, int operations) {
        Timing timer = new Timing();
        timer.start();
        for (int i = 0; i < operations; ++i) {
            arrayList.add(i);
        }
        return timer.finish();
    }


}