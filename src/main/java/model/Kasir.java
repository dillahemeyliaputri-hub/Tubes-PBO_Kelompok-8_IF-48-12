package model;

/**
 * IMPLEMENTASI INHERITANCE (PEWARISAN)
 * Kasir mewarisi seluruh atribut dan method dari User.
 */
public class Kasir extends User {
    private String shift;

    public Kasir() {
        super();
        this.setRole("KASIR");
    }

    public Kasir(int id, String name, String username, String password, String shift) {
        super(id, name, "KASIR", username, password);
        this.shift = shift;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    // Method spesifik Kasir
    public void buatOrder() {
        System.out.println("Kasir " + getName() + " memulai draft order baru.");
    }

    public void buatTransaksi() {
        System.out.println("Kasir " + getName() + " memproses transaksi.");
    }
}
