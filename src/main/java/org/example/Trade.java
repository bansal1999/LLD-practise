package org.example;

import java.time.LocalDateTime;

public class Trade {
    private final String tradeId;
    private final String buyerOrderId;
    private final String sellerOrderId;
    private final String stockSymbol;
    private final int quantity;
    private final double price;
    private final LocalDateTime tradeTimestamp;

    public Trade(String tradeId, String buyerOrderId, String sellerOrderId, String stockSymbol, int quantity, double price) {
        this.tradeId = tradeId;
        this.buyerOrderId = buyerOrderId;
        this.sellerOrderId = sellerOrderId;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.tradeTimestamp = LocalDateTime.now();
    }

    public String getTradeId() {
        return tradeId;
    }

    public String getBuyerOrderId() {
        return buyerOrderId;
    }

    public String getSellerOrderId() {
        return sellerOrderId;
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

    public LocalDateTime getTradeTimeStamp() {
        return tradeTimestamp;
    }

    @Override
    public String toString() {
        return String.format("Trade[id=%s, symbol=%s, qty=%d, price=%.2f, buyer=%s, seller=%s, time=%s]",
                tradeId, stockSymbol, quantity, price, buyerOrderId, sellerOrderId, tradeTimestamp);
    }
}
