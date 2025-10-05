package org.example;

import java.time.LocalDateTime;

public class Order {
    private final String orderId;
    private final String userId;
    private final OrderType orderType;
    private final String stockSymbol;
    private int quantity;
    private final double price;
    private final LocalDateTime orderAcceptedTimestamp;
    private OrderStatus orderStatus;
    private int filledQuantity;
    private final LocalDateTime expiryTime;

    public Order(String orderId, String userId, OrderType orderType, String stockSymbol, double price, LocalDateTime expiryTime, int quantity) {
        this.orderId = orderId;
        this.userId = userId;
        this.orderType = orderType;
        this.stockSymbol = stockSymbol;
        this.price = price;
        this.expiryTime = expiryTime;
        this.quantity = quantity;
        this.orderAcceptedTimestamp = LocalDateTime.now();
        this.filledQuantity = 0;
        this.orderStatus = OrderStatus.ACCEPTED;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getUserId() {
        return userId;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getOrderAcceptedTimestamp() {
        return orderAcceptedTimestamp;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public int getFilledQuantity() {
        return filledQuantity;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setFilledQuantity(int filledQuantity) {
        this.filledQuantity = filledQuantity;
    }

    public int getRemainingQuantity() {
        return quantity - filledQuantity;
    }

    public boolean isExpired() {
        return expiryTime != null && LocalDateTime.now().isAfter(expiryTime);
    }

    @Override
    public String toString() {
        return String.format("Order[id=%s, user=%s, type=%s, symbol=%s, qty=%d, price=%.2f, status=%s, filled=%d]",
                orderId, userId, orderType, stockSymbol, quantity, price, orderStatus, filledQuantity);
    }


}
