package org.example;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class OrderBook {
    private final String symbol;
    private final TreeMap<Double, ConcurrentLinkedQueue<Order>> buyOrders;
    private final TreeMap<Double, ConcurrentLinkedQueue<Order>> sellOrders;

    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public OrderBook(String symbol) {
        this.symbol = symbol;
        this.buyOrders = new TreeMap<>(Collections.reverseOrder());
        this.sellOrders = new TreeMap<>();
    }

    public void addOrder(Order order) {
        lock.writeLock().lock();
        try {
            TreeMap<Double, ConcurrentLinkedQueue<Order>> orders =
                    order.getOrderType() == OrderType.BUY ? buyOrders
                            : sellOrders;
            orders.computeIfAbsent(order.getPrice(), k -> new ConcurrentLinkedQueue<>()).offer(order);

        } finally {
            lock.writeLock().unlock();
        }
    }

    public void removeOrder(Order order) {
        lock.writeLock().lock();
        try {
            TreeMap<Double, ConcurrentLinkedQueue<Order>> orders =
                    order.getOrderType() == OrderType.BUY ? buyOrders : sellOrders;
            ConcurrentLinkedQueue<Order> priceOrders = orders.get(order.getPrice());
            if (priceOrders != null) {
                priceOrders.remove(order);
                if (priceOrders.isEmpty()) {
                    orders.remove(order.getPrice());
                }
            }
        } finally {
            lock.writeLock().unlock();
        }
    }

    public List<Order> getMatchingOrders(Order order) {
        lock.readLock().lock();
        try {
            List<Order> matches = new ArrayList<>();
            TreeMap<Double, ConcurrentLinkedQueue<Order>> oppositeOrders =
                    order.getOrderType() == OrderType.BUY ? sellOrders : buyOrders;

            for (Map.Entry<Double, ConcurrentLinkedQueue<Order>> entry : oppositeOrders.entrySet()) {
                double price = entry.getKey();
                boolean priceMatch = order.getOrderType() == OrderType.BUY ?
                        order.getPrice() >= price : order.getPrice() <= price;
                if (!priceMatch)
                    break;
                for (Order matchOrder : entry.getValue()) {
                    if (matchOrder.getRemainingQuantity() > 0 &&
                            !matchOrder.isExpired() &&
                            matchOrder.getOrderStatus() == OrderStatus.ACCEPTED) {
                        matches.add(matchOrder);
                    }
                }
            }
            return matches;
        } finally {
            lock.readLock().unlock();
        }
    }

    public String getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        lock.readLock().lock();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("\n=== Order Book: ").append(symbol).append(" ===\n");
            sb.append("BUY Orders:\n");
            buyOrders.forEach((price, orders) ->
                    sb.append("  Price: ").append(price).append(" | Orders: ").append(orders.size()).append("\n"));
            sb.append("SELL Orders:\n");
            sellOrders.forEach((price, orders) ->
                    sb.append("  Price: ").append(price).append(" | Orders: ").append(orders.size()).append("\n"));
            return sb.toString();
        } finally {
            lock.readLock().unlock();
        }
    }

}
