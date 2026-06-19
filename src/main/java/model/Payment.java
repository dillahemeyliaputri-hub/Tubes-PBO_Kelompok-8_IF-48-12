package model;

import exception.CustomException;

/**
 * IMPLEMENTASI INTERFACE (KONTRAK DESIGN)
 */
public interface Payment {
    /**
     * Memproses pembayaran berdasarkan tagihan.
     * @param amount Tagihan total yang harus dibayar.
     * @throws CustomException Jika pembayaran tidak valid atau kurang.
     */
    void processPayment(double amount) throws CustomException;
}
