package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales daySales = new DaySales();

        Counter[] counters = {
            new DineInCounter(
                new String[] {"Pizza", "Soup", "Sushi", "Pasta"},
                daySales
            ),
            new OnlineCounter(
                new String[] {"Soup", "Pasta", "Burger", "Pizza"},
                daySales
            )
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main thread was interrupted.");
                return;
            }
        }

        System.out.println("---- Day summary ----");
        int totalRejected = 0;

        for (Counter counter : counters) {
            System.out.println(
                counter.getName() + ": " + counter.getBills()
                + " bill(s), " + counter.getRejected()
                + " rejected, Rs. " + counter.getAmount()
            );
            totalRejected += counter.getRejected();
        }

        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + daySales.getTotal());
    }
}
