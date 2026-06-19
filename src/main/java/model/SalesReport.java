package model;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * REPRESENTASI LAPORAN PENJUALAN HARIAN
 */
public class SalesReport {
    private List<Transaction> transaksiList;

    public SalesReport() {
        this.transaksiList = new ArrayList<>();
    }

    public List<Transaction> getTransaksiList() {
        return transaksiList;
    }

    public void setTransaksiList(List<Transaction> transaksiList) {
        this.transaksiList = transaksiList;
    }

    public void tambahTransaksi(Transaction t) {
        this.transaksiList.add(t);
    }

    /**
     * Menghitung total item terjual dari seluruh transaksi.
     */
    public int getTotalItemTerjual() {
        int total = 0;
        for (Transaction t : transaksiList) {
            for (OrderItem oi : t.getOrder().getItems()) {
                total += oi.getQuantity();
            }
        }
        return total;
    }

    /**
     * Menghitung total transaksi.
     */
    public int getTotalTransaksi() {
        return transaksiList.size();
    }

    /**
     * Menghitung total pendapatan bersih (sum of total)
     */
    public double getTotalPendapatan() {
        double total = 0;
        for (Transaction t : transaksiList) {
            total += t.getTotal();
        }
        return total;
    }

    /**
     * Method untuk mencetak ringkasan ke Console (atau untuk simulasi)
     */
    public void cetakLaporanHarian() {
        System.out.println("==================================================");
        System.out.println("          LAPORAN PENJUALAN KASIR DIGITAL         ");
        System.out.println("==================================================");
        System.out.println("Total Transaksi : " + getTotalTransaksi());
        System.out.println("Total Pendapatan: Rp " + String.format("%,.0f", getTotalPendapatan()));
        System.out.println("Total Item Terjual: " + getTotalItemTerjual() + " pcs");
        System.out.println("--------------------------------------------------");
        System.out.println("Detail Transaksi:");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        for (Transaction t : transaksiList) {
            System.out.println("TX-" + t.getId() + " | Tanggal: " + t.getTransactionDate().format(dtf) + 
                               " | Total: Rp " + String.format("%,.0f", t.getTotal()) + 
                               " | Bayar: Rp " + String.format("%,.0f", t.getPaymentAmount()) + 
                               " | Kembali: Rp " + String.format("%,.0f", t.getChangeAmount()));
        }
        System.out.println("==================================================");
    }
}
