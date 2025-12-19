package org.trial.task1712;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;

public class Manager { //singleton
    private static final Manager ourInstance = new Manager();

    private final List<Table> restaurantTables = new ArrayList<>(10);
    private int currentIndex = 0;

    private final Queue<Order> orderQueue = new ConcurrentLinkedDeque<Order>();
    private final Queue<Dishes> dishesQueue = new ConcurrentLinkedDeque<Dishes>();

    public synchronized static Manager getInstance() {
        return ourInstance;
    }

    private Manager() { //create 10 tables
        for (int i = 0; i < 10; i++) {
            restaurantTables.add(new Table());
        }
    }

    public synchronized Table getNextTable() { // waiter walks in a circle from 1 table to 10
        Table table = restaurantTables.get(currentIndex);
        currentIndex = (currentIndex + 1) % 10;
        return table;
    }

    public Queue<Order> getOrderQueue() {
        return orderQueue;
    }

    public Queue<Dishes> getDishesQueue() {
        return dishesQueue;
    }
}
