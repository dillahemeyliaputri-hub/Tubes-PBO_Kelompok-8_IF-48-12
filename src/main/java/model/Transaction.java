package model;

import java.time.LocalDateTime;

/**
 * REPRESENTASI TRANSAKSI PENJUALAN FINAL BELANJAAN
 */
public class Transaction {
    private int id;
    private Order order;
    private LocalDateTime transactionDate;
    private double total;
    private double discount;
    private double paymentAmount;
    private double changeAmount;

    public Transaction() {
        this.transactionDate = LocalDateTime.now();
    }

    public Transaction(int id, Order order, double total, double discount, double paymentAmount, double changeAmount) {
        this.id = id;
        this.order = order;
        this.transactionDate = LocalDateTime.now();
        this.total = total;
        this.discount = discount;
        this.paymentAmount = paymentAmount;
        this.changeAmount = changeAmount;
    }

    // Encapsulation: getters/setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public double getChangeAmount() {
        return changeAmount;
    }

    public void setChangeAmount(double changeAmount) {
        this.changeAmount = changeAmount;
    }
}
