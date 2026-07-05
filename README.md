# TugasUAS
Fadel Saputra - 2410010274
# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi **Sistem Manajemen Penyewaan Kamera** menggunakan bahasa Java sebagai tugas akhir mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini digunakan untuk membantu proses pengelolaan penyewaan kamera pada sebuah rental kamera. Pengguna dapat memasukkan data penyewa, memilih jenis kamera yang akan disewa (DSLR atau Mirrorless), menentukan lama penyewaan, kemudian sistem akan menghitung total biaya penyewaan secara otomatis.

Selain itu, aplikasi juga menyediakan fitur untuk menampilkan seluruh data penyewaan, mencari data penyewa berdasarkan nama, menghapus data penyewaan, dan menghitung total pendapatan rental.

Aplikasi ini mengimplementasikan berbagai konsep Object Oriented Programming (OOP) seperti Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.

---

# Penjelasan Kode

Berikut adalah bagian kode yang berkaitan dengan konsep-konsep OOP.

## 1. Class

Class merupakan blueprint atau cetakan dalam pembuatan object.

Pada program ini terdapat empat class yaitu `Kamera`, `DSLR`, `Mirrorless`, dan `Main`.

```java
public class Kamera{

}

public class DSLR extends Kamera{

}

public class Mirrorless extends Kamera{

}

public class Main{

}
```

---

## 2. Object

Object merupakan hasil instansiasi dari suatu class.

Pada program ini object dibuat ketika pengguna memilih jenis kamera.

```java
data[jumlah] = new DSLR(kode, nama, lama);

data[jumlah] = new Mirrorless(kode, nama, lama);
```

---

## 3. Atribut

Atribut merupakan variabel yang dimiliki oleh class.

```java
private String kodeSewa;
private String namaPenyewa;
private int lamaSewa;
protected int hargaPerHari;
```

---

## 4. Constructor

Constructor akan dijalankan ketika object pertama kali dibuat.

```java
public Kamera(String kodeSewa,
              String namaPenyewa,
              int lamaSewa){

    this.kodeSewa = kodeSewa;
    this.namaPenyewa = namaPenyewa;
    this.lamaSewa = lamaSewa;

}

public DSLR(String kodeSewa,
            String namaPenyewa,
            int lamaSewa){

    super(kodeSewa,namaPenyewa,lamaSewa);

    this.hargaPerHari = 150000;

}

public Mirrorless(String kodeSewa,
                  String namaPenyewa,
                  int lamaSewa){

    super(kodeSewa,namaPenyewa,lamaSewa);

    this.hargaPerHari = 200000;

}
```

---

## 5. Mutator

Mutator atau Setter digunakan untuk mengubah nilai atribut.

```java
public void setKodeSewa(String kodeSewa){
    this.kodeSewa = kodeSewa;
}

public void setNamaPenyewa(String namaPenyewa){
    this.namaPenyewa = namaPenyewa;
}

public void setLamaSewa(int lamaSewa){
    this.lamaSewa = lamaSewa;
}
```

---

## 6. Accessor

Accessor atau Getter digunakan untuk mengambil nilai atribut.

```java
public String getKodeSewa(){
    return kodeSewa;
}

public String getNamaPenyewa(){
    return namaPenyewa;
}

public int getLamaSewa(){
    return lamaSewa;
}

public int getHargaPerHari(){
    return hargaPerHari;
}
```

---

## 7. Encapsulation

Encapsulation diterapkan dengan membuat atribut menjadi private sehingga hanya dapat diakses menggunakan getter dan setter.

```java
private String kodeSewa;
private String namaPenyewa;
private int lamaSewa;
```

---

## 8. Inheritance

Inheritance diterapkan ketika class DSLR dan Mirrorless mewarisi class Kamera.

```java
public class DSLR extends Kamera{

}

public class Mirrorless extends Kamera{

}
```

Dengan inheritance, kedua class dapat menggunakan atribut dan method milik class Kamera.

---

## 9. Polymorphism

Polymorphism diterapkan menggunakan Method Overriding.

Class Kamera

```java
public String getJenisKamera(){

    return "Kamera";

}
```

Class DSLR

```java
@Override
public String getJenisKamera(){

    return "DSLR";

}
```

Class Mirrorless

```java
@Override
public String getJenisKamera(){

    return "Mirrorless";

}
```

Program juga menggunakan object bertipe parent class.

```java
Kamera[] data = new Kamera[100];
```

Array tersebut dapat menyimpan object DSLR maupun Mirrorless.

---

## 10. Seleksi

Seleksi digunakan untuk menentukan jenis kamera dan menu program.

Contoh if else

```java
if(jenis==1){

    data[jumlah]=new DSLR(kode,nama,lama);

}else if(jenis==2){

    data[jumlah]=new Mirrorless(kode,nama,lama);

}
```

Contoh switch

```java
switch(pilih){

case 1:

...

break;

case 2:

...

break;

}
```

---

## 11. Perulangan

Program menggunakan perulangan do while dan for.

```java
do{

}while(pilih!=6);
```

dan

```java
for(int i=0;i<jumlah;i++){

    data[i].tampilData();

}
```

---

## 12. Input Output Sederhana

Program menggunakan Scanner untuk menerima input dari pengguna.

```java
Scanner input = new Scanner(System.in);

System.out.print("Nama Penyewa : ");

String nama=input.nextLine();

System.out.println("Data berhasil ditambahkan.");
```

---

## 13. Array

Program menggunakan array object untuk menyimpan seluruh data penyewaan.

```java
Kamera[] data = new Kamera[100];
```

Data disimpan ke dalam array.

```java
data[jumlah]=new DSLR(kode,nama,lama);
```

atau

```java
data[jumlah]=new Mirrorless(kode,nama,lama);
```

---

## 14. Error Handling

Program menggunakan try catch untuk menangani kesalahan input.

```java
try{

    pilih=input.nextInt();

}catch(InputMismatchException e){

    System.out.println("Input harus berupa angka!");

    input.nextLine();

}
```

---

# Usulan Nilai

| No | Materi | Nilai |
| :-: | ---------------- | :---: |
| 1 | Class | 5 |
| 2 | Object | 5 |
| 3 | Atribut | 5 |
| 4 | Constructor | 5 |
| 5 | Mutator | 5 |
| 6 | Accessor | 5 |
| 7 | Encapsulation | 5 |
| 8 | Inheritance | 5 |
| 9 | Polymorphism | 10 |
| 10 | Seleksi | 5 |
| 11 | Perulangan | 5 |
| 12 | IO Sederhana | 10 |
| 13 | Array | 15 |
| 14 | Error Handling | 15 |
| | **TOTAL** | **100** |

---

# Cara Menjalankan Program

1. Buka project menggunakan NetBeans atau IDE Java lainnya.
2. Jalankan file **Main.java**.
3. Pilih menu yang tersedia.
4. Masukkan data penyewa.
5. Program akan menghitung total biaya penyewaan secara otomatis.
6. Gunakan menu lain untuk melihat, mencari, menghapus data, atau melihat total pendapatan.

---

# Pembuat

**Nama :** Fadel Saputra

**NPM :** *(2410010274)*

**Program Studi :** Teknik Informatika

**Universitas :** Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin
