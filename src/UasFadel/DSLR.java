/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UasFadel;

/**
 *
 * @author user
 */

    public class DSLR extends Kamera {

    // Constructor
    public DSLR(String kodeSewa, String namaPenyewa, int lamaSewa) {

        super(kodeSewa, namaPenyewa, lamaSewa);

        this.hargaPerHari = 150000;

    }

    // Polymorphism (Overriding)
    @Override
    public String getJenisKamera() {

        return "DSLR";

    }

}

 
