package org.trial.task1712;

public class Cook implements Runnable {
    public boolean continueWorking = true;

    @Override
    public void run() {
        boolean needToWait;
        while (continueWorking || needToCookOrders()) {
            try {
                synchronized (this) {
                    needToWait = !needToCookOrders();
                    if (!needToWait) {
                        cook();
                    }
                }

                if (continueWorking && needToWait) {
                    System.out.println("Кухар відпочиває");
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {

            }
        }
    }

    private void cook() throws InterruptedException {
        Manager manager = Manager.getInstance();

        Order order = manager.getOrderQueue().poll(); // кухар бере замовлення з черги
        System.out.println(String.format("Замовлення готуватиметься %d мс для столу №%d", order.getTime(), order.getTableNumber()));
        Thread.sleep(order.getTime());     // готуємо страву

        Dishes dishes = new Dishes(order.getTableNumber());       // це готова страва
        System.out.println(String.format("Замовлення для столу №%d готове", dishes.getTableNumber()));
        manager.getDishesQueue().add(dishes);
    }

    private boolean needToCookOrders() {
        return !Manager.getInstance().getOrderQueue().isEmpty();
    }
}
