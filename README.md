# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini merupakan aplikasi sederhana penjualan produk skincare menggunakan bahasa pemrograman Java sebagai tugas akhir mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini digunakan untuk menampilkan katalog produk skincare serta melakukan pembelian produk. Program akan menampilkan informasi produk seperti nama produk, harga, stok, dan manfaat (khusus produk serum). Setelah pengguna memilih produk dan jumlah pembelian, stok akan otomatis berkurang apabila stok masih tersedia.

Program ini menerapkan berbagai konsep dasar Pemrograman Berorientasi Objek (Object Oriented Programming/OOP) seperti Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Polymorphism (Overriding), Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.

---

# Penjelasan Kode

## 1. Class
Class merupakan cetakan (blueprint) untuk membuat object.
Pada program ini terdapat tiga class yaitu:
- ProdukSkincare
- Serum
- MainSkincare

```java
public class ProdukSkincare {

}

public class Serum extends ProdukSkincare {

}

public class MainSkincare {

}
```

---

## 2. Object

Object adalah hasil pembuatan dari class.
Pada program ini object dibuat pada array katalog.
```java
ProdukSkincare[] katalog = {
    new Serum("Serum Niacinamide", 75000, 10, "Mencerahkan"),
    new Serum("Serum Salicylic", 80000, 5, "Anti Jerawat"),
    new ProdukSkincare("Sunscreen SPF 50", 50000, 15)
};
```

---

## 3. Atribut
Atribut merupakan variabel yang dimiliki oleh suatu class.
```java
private String namaProduk;
private int harga;
private int stok;
```

Pada class Serum terdapat atribut tambahan.

```java
private String manfaat;
```

---

## 4. Constructor
Constructor digunakan untuk menginisialisasi object saat pertama kali dibuat.
```java
public ProdukSkincare(String namaProduk, int harga, int stok) {
    this.namaProduk = namaProduk;
    this.harga = harga;
    this.stok = stok;
}
```

Constructor pada class Serum.

```java
public Serum(String namaProduk, int harga, int stok, String manfaat) {
    super(namaProduk, harga, stok);
    this.manfaat = manfaat;
}
```

---

## 5. Mutator (Setter)
Setter digunakan untuk mengubah nilai atribut.
```java
public void setStok(int stok) {
    this.stok = stok;
}
```

---

## 6. Accessor (Getter)
Getter digunakan untuk mengambil nilai atribut.
```java
public String getNamaProduk() {
    return namaProduk;
}

public int getHarga() {
    return harga;
}

public int getStok() {
    return stok;
}
```

---

## 7. Encapsulation
Encapsulation dilakukan dengan membuat atribut menjadi private sehingga hanya dapat diakses melalui getter dan setter.
```java
private String namaProduk;
private int harga;
private int stok;
```

---

## 8. Inheritance
Inheritance digunakan agar class Serum mewarisi seluruh atribut dan method dari ProdukSkincare.
```java
public class Serum extends ProdukSkincare {

}
```

---

## 9. Polymorphism (Overriding)
Polymorphism diterapkan menggunakan method overriding pada method tampilkaninfo().
```java
@Override
public void tampilkaninfo() {
    super.tampilkaninfo();
    System.out.println(" Manfaat    : " + manfaat);
}
```

---

## 10. Seleksi
Program menggunakan percabangan if-else untuk memeriksa stok dan pilihan menu.
```java
if (no >= 0 && no < 3 && katalog[no].getStok() >= jml) {
    katalog[no].setStok(katalog[no].getStok() - jml);
    System.out.println(">> Sukses beli");
} else {
    System.out.println(">> GAGAL");
}
```

---

## 11. Perulangan
Program menggunakan perulangan while dan for.
Perulangan while digunakan untuk menampilkan menu terus menerus.
```java
while (true) {

}
```

Perulangan for digunakan untuk menampilkan seluruh katalog produk.
```java
for (ProdukSkincare p : katalog) {
    p.tampilkaninfo();
}
```

---

## 12. Input Output Sederhana

Input menggunakan Scanner.
```java
Scanner input = new Scanner(System.in);
```
Output menggunakan System.out.println().
```java
System.out.println("Terima kasih sudah berbelanja!");
```

---

## 13. Array
Program menggunakan array untuk menyimpan daftar produk skincare.
```java
ProdukSkincare[] katalog = {
    ...
};
```

---

## 14. Error Handling
Program menggunakan try-catch untuk menangani kesalahan input.
```java
try {
} catch (InputMismatchException e) {
    System.out.println(">> ERROR: Masukkan angka, jangan huruf!");
}
```

---

## Usulan Nilai

| No  | Materi         | Nilai   |
|:---:|----------------|:-------:|
| 1   | Class          |   5     |
| 2   | Object         |   5     |
| 3   | Atribut        |   5     |
| 4   | Constructor    |   5     |
| 5   | Mutator        |   5     |
| 6   | Accessor       |   5     |
| 7   | Encapsulation  |   5     |
| 8   | Inheritance    |   5     |
| 9   | Polymorphism   |  10     |
| 10  | Seleksi        |   5     |
| 11  | Perulangan     |   5     |
| 12  | IO Sederhana   |  10     |
| 13  | Array          |  15     |
| 14  | Error Handling |  15     |
|     | **TOTAL**      | **100** |

---
## Pembuat

Nama: Dimma
NPM: 2410010347
