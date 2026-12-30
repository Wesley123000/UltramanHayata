package com.example.ultramanhayata.util;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class MainThreadQueue {

    public static final MainThreadQueue CLIENT = new MainThreadQueue();

    private final Queue<Runnable> tasks = new ConcurrentLinkedQueue<Runnable>();

    public void add(Runnable task) {
        tasks.add(task);
    }

    public void run() {
        // Tasks added while running wait until the next tick.
        for (int i = tasks.size(); i > 0; i--) {
            Runnable task = tasks.poll();
            if (task == null) {
                return;
            }
            task.run();
        }
    }

    public void clear() {
        tasks.clear();
    }
}
