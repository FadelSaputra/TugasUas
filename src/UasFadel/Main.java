/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UasFadel;


/**
 *
 * @author user
 */

    import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Kamera[] data = new Kamera[100];

        int jumlah = 0;
        int pilih;

        do {

            System.out.println("\n=================================");
            System.out.println("   RENTAL KAMERA");
            System.out.println("=================================");
            System.out.println("1. Tambah Penyewaan");
            System.out.println("2. Lihat Data");
            System.out.println("3. Cari Penyewa");
            System.out.println("4. Hapus Data");
            System.out.println("5. Total Pendapatan");
            System.out.println("6. Keluar");
            System.out.print("Pilih Menu : ");

            try {

                pilih = input.nextInt();
                input.nextLine();

                switch (pilih) {

                    case 1:

                        System.out.print("Kode Sewa : ");
                        String kode = input.nextLine();

                        System.out.print("Nama Penyewa : ");
                        String nama = input.nextLine();

                        System.out.println("Jenis Kamera");
                        System.out.println("1. DSLR");
                        System.out.println("2. Mirrorless");
                        System.out.print("Pilih : ");
                        int jenis = input.nextInt();

                        System.out.print("Lama Sewa (Hari) : ");
                        int lama = input.nextInt();

                        if (jenis == 1) {

                            data[jumlah] = new DSLR(kode, nama, lama);

                        } else if (jenis == 2) {

                            data[jumlah] = new Mirrorless(kode, nama, lama);

                        } else {

                            System.out.println("Jenis kamera tidak tersedia.");
                            break;

                        }

                        jumlah++;

                        System.out.println("Data berhasil ditambahkan.");

                        break;

                    case 2:

                        if (jumlah == 0) {

                            System.out.println("Belum ada data.");

                        } else {

                            System.out.println("\n===== DATA PENYEWA =====");

                            for (int i = 0; i < jumlah; i++) {

                                data[i].tampilData();

                            }

                        }

                        break;

                    case 3:

                        input.nextLine();

                        System.out.print("Masukkan Nama Penyewa : ");
                        String cari = input.nextLine();

                        boolean ketemu = false;

                        for (int i = 0; i < jumlah; i++) {

                            if (data[i].getNamaPenyewa().equalsIgnoreCase(cari)) {

                                data[i].tampilData();

                                ketemu = true;

                            }

                        }

                        if (!ketemu) {

                            System.out.println("Data tidak ditemukan.");

                        }

                        break;

                    case 4:

                        input.nextLine();

                        System.out.print("Masukkan Kode Sewa : ");
                        String hapus = input.nextLine();

                        boolean ditemukan = false;

                        for (int i = 0; i < jumlah; i++) {

                            if (data[i].getKodeSewa().equalsIgnoreCase(hapus)) {

                                for (int j = i; j < jumlah - 1; j++) {

                                    data[j] = data[j + 1];

                                }

                                jumlah--;

                                ditemukan = true;

                                System.out.println("Data berhasil dihapus.");

                                break;

                            }

                        }

                        if (!ditemukan) {

                            System.out.println("Kode tidak ditemukan.");

                        }

                        break;

                    case 5:

                        int total = 0;

                        for (int i = 0; i < jumlah; i++) {

                            total += data[i].hitungTotal();

                        }

                        System.out.println("===========================");
                        System.out.println("Total Pendapatan Rental");
                        System.out.println("Rp " + total);
                        System.out.println("===========================");

                        break;

                    case 6:

                        System.out.println("Terima kasih telah menggunakan aplikasi.");

                        break;

                    default:

                        System.out.println("Menu tidak tersedia.");

                }

            } catch (InputMismatchException e) {

                System.out.println("Input harus berupa angka!");

                input.nextLine();

                pilih = 0;

            }

        } while (pilih != 6);

    }

}
