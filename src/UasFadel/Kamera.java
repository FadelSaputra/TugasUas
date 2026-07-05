/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UasFadel;

/**
 *
 * @author user
 */
public class Kamera {
    

    // Encapsulation
    private String kodeSewa;
    private String namaPenyewa;
    private int lamaSewa;
    protected int hargaPerHari;

    // Constructor Kosong
    public Kamera() {

    }

    // Constructor Berparameter
    public Kamera(String kodeSewa, String namaPenyewa, int lamaSewa) {
        this.kodeSewa = kodeSewa;
        this.namaPenyewa = namaPenyewa;
        this.lamaSewa = lamaSewa;
    }

    // ======================
    // Mutator (Setter)
    // ======================

    public void setKodeSewa(String kodeSewa) {
        this.kodeSewa = kodeSewa;
    }

    public void setNamaPenyewa(String namaPenyewa) {
        this.namaPenyewa = namaPenyewa;
    }

    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }

    // ======================
    // Accessor (Getter)
    // ======================

    public String getKodeSewa() {
        return kodeSewa;
    }

    public String getNamaPenyewa() {
        return namaPenyewa;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public int getHargaPerHari() {
        return hargaPerHari;
    }

    // Akan dioverride oleh child class
    public String getJenisKamera() {
        return "Kamera";
    }

    // Menghitung biaya sewa
    public int hitungTotal() {
        return hargaPerHari * lamaSewa;
    }

    // Menampilkan data
    public void tampilData() {

        System.out.println("==============================");
        System.out.println("Kode Sewa      : " + kodeSewa);
        System.out.println("Nama Penyewa   : " + namaPenyewa);
        System.out.println("Jenis Kamera   : " + getJenisKamera());
        System.out.println("Harga / Hari   : Rp " + hargaPerHari);
        System.out.println("Lama Sewa      : " + lamaSewa + " Hari");
        System.out.println("Total Bayar    : Rp " + hitungTotal());
        System.out.println("==============================");

    }

}


