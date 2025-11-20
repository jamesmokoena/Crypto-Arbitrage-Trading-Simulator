package org.example.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Trade {
    private String exchangeName;
    private String symbol;
    private BigDecimal price;
    private BigDecimal quantity;
    private LocalDateTime timestamp;
    private boolean isBuy;

    public Trade(String exchangeName, String symbol, BigDecimal price, BigDecimal quantity, boolean isBuy) {
        this.exchangeName = exchangeName;
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = LocalDateTime.now();
        this.isBuy = isBuy;
    }

    public BigDecimal getTotalValue() {
        return price.multiply(quantity);

    }

    // Getters
    public String getExchangeName() { return exchangeName; }
    public String getSymbol() { return symbol; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getQuantity() { return quantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public boolean isBuy() { return isBuy; }
}
