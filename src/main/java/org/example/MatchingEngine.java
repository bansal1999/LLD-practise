package org.example;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class MatchingEngine {
    private final ConcurrentHashMap<String, OrderBook> orderBooks;
    private final AtomicLong tradeIdGenerator;

    public MatchingEngine() {
        this.orderBooks = new ConcurrentHashMap<>();
        this.tradeIdGenerator = new AtomicLong(1);
    }

    private void updateOrderStatus(Order order){
        if(order.getRemainingQuantity() == 0){
            order.setOrderStatus(OrderStatus.FILLED);
        } else if (order.getFilledQuantity() > 0) {
            order.setOrderStatus(OrderStatus.PARTIALLY_FILLED);
        }
    }


    public void removeOrder(Order order){
        OrderBook orderBook =  orderBooks.get(order.getStockSymbol());
        if(orderBook != null){
            orderBook.removeOrder(order);
        }
    }


    public OrderBook getOrderBook(String symbol){
        return orderBooks.get(symbol);
    }

}
