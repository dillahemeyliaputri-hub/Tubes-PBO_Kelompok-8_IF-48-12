package model;

import exception.CustomException;

/**
 * IMPLEMENTASI REALISASI INTERFACE
 * Mengurus pembayaran tunai dengan validasi kembalian.
 */
public class CashPayment implements Payment {
    private double cashAmount;
    private double changeAmount;

    public CashPayment(double cashAmount) {
        this.cashAmount = cashAmount;
    }

    public double getCashAmount() {
        return cashAmount;
    }

    public double getChangeAmount() {
        return changeAmount;
    }

    @Override
    public void processPayment(double amount) throws CustomException {
        // Exception Handling: Cek apakah uang kurang
        if (cashAmount < amount) {
            double kurang = amount - cashAmount;
            throw new CustomException("Pembayaran kurang! Kurang sebesar Rp " + String.format("%,.0f", kurang));
        }
        this.changeAmount = cashAmount - amount;
    }
}
